import java.io.File;

public class S7_1 {
    public static void main(String[] args) {
        String directoryPath = ".";
        File directory = new File(directoryPath);
        
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("指定的目录不存在或不是目录");
            return;
        }
        
        File[] files = directory.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("目录为空");
            return;
        }
        
        boolean foundExe = false;
        System.out.println("D盘目录 " + directoryPath + " 下的.exe文件：");
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".exe")) {
                System.out.println(file.getName());
                foundExe = true;
            }
        }
        
        if (!foundExe) {
            System.out.println("未找到.exe文件");
        }
    }
}