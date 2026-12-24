# -*- coding: utf-8 -*-
# 实验7 任务1：读取两个文本文件，合并后写入 merged.txt
# 分别演示 read()、readlines()、readline() 三种读取方式

# 1. 用 read() 一次性读出 file1.txt 的全部内容
with open("file1.txt", "r", encoding="utf-8") as f1:
    text1 = f1.read()
print("file1.txt 的内容（read() 整体读取）：")
print(text1)

# 2. 用 readlines() 按行读取 file2.txt，得到一个列表
with open("file2.txt", "r", encoding="utf-8") as f2:
    lines2 = f2.readlines()
print("file2.txt 的内容（readlines() 按行读取）：")
for line in lines2:
    print(line.rstrip())

# 3. 把 file2.txt 的内容追加到 file1.txt 的内容之后，写入新文件
with open("merged.txt", "w", encoding="utf-8") as fm:
    fm.write(text1)                     # 先写入 file1 的内容
    if not text1.endswith("\n"):        # 保证合并处有换行
        fm.write("\n")
    fm.writelines(lines2)               # 再写入 file2.txt 的内容
print("合并完成，已生成 merged.txt")

# 4. 用 readline() 逐行读回 merged.txt，检查合并结果
print("merged.txt 的内容（readline() 逐行读取）：")
with open("merged.txt", "r", encoding="utf-8") as fm:
    n = 0
    while True:
        line = fm.readline()
        if line == "":                  # 读到空字符串说明文件结束
            break
        n += 1
        print("第 %d 行：%s" % (n, line.rstrip()))