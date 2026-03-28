
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            String s = br.readLine();

            int count1 = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') count1++;
            }
            int count0 = n - count1;
            if (count1 % 2 == 0) {
                System.out.println(count1);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) == '1') {
                        sb.append((i + 1)).append(" ");
                    }
                }
                System.out.println(sb.toString().trim());
            }
            else if (count0 % 2 != 0) {
                System.out.println(count0);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) == '0') {
                        sb.append((i + 1)).append(" ");
                    }
                }
                System.out.println(sb.toString().trim());
            }
            else {
                System.out.println("-1");
            }
        }
    }
}