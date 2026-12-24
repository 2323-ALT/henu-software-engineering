import java.io.*;

public class S7_2 {
    public static void main(String[] args) {
        String sourcePath = "test.mp3";
        String dest1Path = "copy1.mp3";
        String dest2Path = "copy2.mp3";
        
        long time1 = copyWithByteStream(sourcePath, dest1Path);
        long time2 = copyWithBufferedByteStream(sourcePath, dest2Path);
        
        System.out.println("使用字节流复制时间: " + time1 + " 毫秒");
        System.out.println("使用字节缓冲流复制时间: " + time2 + " 毫秒");
    }
    
    public static long copyWithByteStream(String source, String dest) {
        long start = System.currentTimeMillis();
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(dest)) {
            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis() - start;
    }
    
    public static long copyWithBufferedByteStream(String source, String dest) {
        long start = System.currentTimeMillis();
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
            byte[] buffer = new byte[1024 * 1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis() - start;
    }
}