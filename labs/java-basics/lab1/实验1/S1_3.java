public class S1_3 {
    static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        long result = 1;
        for(int i = 1; i <= n; i++) {
            result = result * i;
        }
        System.out.println(n + "! = " + result);
    }
}
