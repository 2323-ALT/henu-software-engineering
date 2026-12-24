import java.io.*;

public class S7_5 {
    public static void main(String[] args) {
        String sourceDir = "src";
        String destDir = "dest";
        String extension = ".java";
        
        copyFilesByType(sourceDir, destDir, extension);
        System.out.println("文件复制完成");
    }
    
    public static void copyFilesByType(String sourceDir, String destDir, String extension) {
        File sourceDirectory = new File(sourceDir);
        File destDirectory = new File(destDir);
        
        if (!sourceDirectory.exists() || !sourceDirectory.isDirectory()) {
            System.out.println("源目录不存在或不是目录");
            return;
        }
        
        if (!destDirectory.exists()) {
            destDirectory.mkdirs();
        }
        
        File[] files = sourceDirectory.listFiles();
        if (files == null) {
            return;
        }
        
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(extension)) {
                File destFile = new File(destDirectory, file.getName());
                copyFile(file, destFile);
            }
        }
    }
    
    public static void copyFile(File source, File dest) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
            byte[] buffer = new byte[1024 * 1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            System.out.println("复制文件: " + source.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}