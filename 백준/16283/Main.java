import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());

        int count = 0;
        for(int x = 1; x<n;x++) { // x는 양의 수
            int y = n - x; // y는 염수의 수
                if(a * x + b * y == w) {
                    sb.append(x).append(" ").append(y);
                    count++;
                }
            }

        if(count != 1) {
            System.out.println(-1);
            return;
        }

        System.out.println(sb.toString());
    }
}
