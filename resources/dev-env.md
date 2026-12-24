# 开发环境配置说明（2026-12-24 整理）

## 一、Python：三个解释器，已统一默认入口

| 解释器 | 版本 | 位置 | 怎么用 |
| --- | --- | --- | --- |
| 主用（默认） | 3.10.8 | `C:\Users\13523\AppData\Local\Programs\Python\Python310` | 直接敲 `python` / `pip` |
| Anaconda | 3.14.6 | `D:\python\Anaconda3` | 先 `conda activate base` |
| 应用商店版 | 3.13.14 | WindowsApps（MSIX 安装） | `py -3.13` |

已做的改动：

1. 设置用户环境变量 `PY_PYTHON=3.10`，让 `py` 命令和 `python` 指向同一个解释器（原来 `py` 默认是 3.13，`python` 是 3.10）。
2. 执行 `conda config --set auto_activate_base false`，关闭 Anaconda base 自动激活。
   原来 PowerShell 一启动就把 `D:\python\Anaconda3` 插到 PATH 最前面，导致 PowerShell 里 `python` 是 3.14.6、cmd 里却是 3.10.8，装库和运行代码用的不是同一个环境。

修改后的效果：cmd、PowerShell、PyCharm（3.10 解释器）都指向 3.10.8，`pip` 与 `python` 始终配套。

### 装库规则

```powershell
python -m pip install 包名
```

不要裸敲 `pip install`——`pip` 有时会指向另一个解释器的 Scripts 目录，这是"装完提示 module not found"的头号原因。

需要 Anaconda 的库时：

```powershell
conda activate base
python -m pip install 包名
conda deactivate
```

注意：3.10 已于 2026 年 10 月停止维护，专业课用没问题；新项目建议用 `py -3.13` 或在 Anaconda 里建 3.12/3.13 环境。

## 二、Java：JAVA_HOME 已正确，无需再配

- 默认 `java` / `javac`：Oracle JDK 21.0.9，`C:\Program Files\Java\jdk-21`（PATH 里靠 `Common Files\Oracle\Java\javapath` 转发）
- 另一套：Azul Zulu JDK 21，`C:\Program Files\Zulu\zulu-21`（排在后面，只在显式指定时使用）
- `JAVA_HOME`：用户级已设为 `C:\Program Files\Java\jdk-21`，与默认 `java` 一致

验证：`javac -version` 应输出 `javac 21.0.9`；Maven / Gradle 读 `JAVA_HOME`，可以直接用。

> 想彻底只留一套 JDK，可把系统 PATH 中的 `C:\Program Files\Zulu\zulu-21\bin` 删掉（需要管理员），不删也没有冲突。

## 三、C/C++：三套工具链现状

| 工具 | 可用性 | 说明 |
| --- | --- | --- |
| `gcc` / `g++` | 普通终端直接可用 | `C:\Program Files (x86)\Dev-Cpp\MinGW64\bin`（用户 PATH 已含） |
| `cl`（MSVC） | PowerShell 直接可用 | 由 `%LOCALAPPDATA%\DeveloperTools\Msvc.PowerShell.ps1` 包装，首次调用自动加载 VS 环境 |
| `cmake` / `ninja` | 在 MSVC 环境下可用 | 本次已把 VS 自带的 CMake 3.31.6 / Ninja 一并加进会话 PATH |

要点：

- 普通终端敲 `gcc` 提示找不到，通常是"终端在改 PATH 之前就打开了"。新开一个窗口即可，不用再改配置。
- Dev-C++ 自带的是 TDM-GCC **4.9.2（2014 年）**，只支持到 C++11 左右。写 C++17/20 会报语法错误，属于编译器太老，不是代码问题。需要新标准时用 `cl`（VS2022，19.44），或换新版 MinGW。
- `cl` 只在 PowerShell 里可用（cmd 不认识这个函数）。cmd 里要用 MSVC，请从开始菜单打开 **x64 Native Tools Command Prompt for VS 2022**。
- 在 PowerShell 里想一次性拿到完整 VS 工具链（含 link、nmake、cmake、ninja）：

```powershell
Enter-MsvcEnvironment
```

## 四、自检命令

```powershell
python -V;                      # 期望 3.10.8
python -m pip -V;               # 期望 pip 22.x ... (python 3.10)
py -V;                          # 期望 3.10.8
java -version; javac -version;  # 期望 21.0.9
"JAVA_HOME=$env:JAVA_HOME";     # 期望 C:\Program Files\Java\jdk-21
gcc --version;                  # 期望 tdm64 4.9.2
cl                              # 期望 MSVC 19.44 的用法提示
```

环境变量的改动对**已经打开**的终端不生效，改完请新开窗口。
