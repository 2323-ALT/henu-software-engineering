import java.io.*;

public class S7_3 {
    public static void main(String[] args) {
        String source = "source.txt";
        String dest1 = "dest1.txt";
        String dest2 = "dest2.txt";
        String dest3 = "dest3.txt";
        String dest4 = "dest4.txt";
        String dest5 = "dest5.txt";
        
        copyWithInputStreamReader(source, dest1);
        copyWithInputStreamReaderCharArray(source, dest2);
        copyWithFileReader(source, dest3);
        copyWithFileReaderCharArray(source, dest4);
        copyWithBufferedReader(source, dest5);
        
        System.out.println("所有文件拷贝完成");
    }
    
    public static void copyWithInputStreamReader(String source, String dest) {
        try (InputStreamReader isr = new InputStreamReader(new FileInputStream(source), "UTF-8");
             OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(dest), "UTF-8")) {
            int data;
            while ((data = isr.read()) != -1) {
                osw.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void copyWithInputStreamReaderCharArray(String source, String dest) {
        try (InputStreamReader isr = new InputStreamReader(new FileInputStream(source), "UTF-8");
             OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(dest), "UTF-8")) {
            char[] buffer = new char[1024];
            int len;
            while ((len = isr.read(buffer)) != -1) {
                osw.write(buffer, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void copyWithFileReader(String source, String dest) {
        try (FileReader fr = new FileReader(source);
             FileWriter fw = new FileWriter(dest)) {
            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void copyWithFileReaderCharArray(String source, String dest) {
        try (FileReader fr = new FileReader(source);
             FileWriter fw = new FileWriter(dest)) {
            char[] buffer = new char[1024];
            int len;
            while ((len = fr.read(buffer)) != -1) {
                fw.write(buffer, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void copyWithBufferedReader(String source, String dest) {
        try (BufferedReader br = new BufferedReader(new FileReader(source));
             BufferedWriter bw = new BufferedWriter(new FileWriter(dest))) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}