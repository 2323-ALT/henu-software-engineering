import java.io.*;

public class S7_6 {
    public static void main(String[] args) {
        String sourcePath = "s.txt";
        String destPath = "ss.txt";
        
        String content = readFile(sourcePath);
        if (content != null) {
            char[] chars = content.toCharArray();
            java.util.Arrays.sort(chars);
            String sortedContent = new String(chars);
            writeFile(destPath, sortedContent);
            System.out.println("排序前: " + content);
            System.out.println("排序后: " + sortedContent);
        }
    }
    
    public static String readFile(String filePath) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            int data;
            while ((data = br.read()) != -1) {
                sb.append((char) data);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return sb.toString();
    }
    
    public static void writeFile(String filePath, String content) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}