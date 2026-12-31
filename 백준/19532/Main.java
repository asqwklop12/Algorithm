import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[6];

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int f = Integer.parseInt(st.nextToken());

        for(int x = -999; x<=999;x++) {
            for(int y = -999; y<=999;y++) {
                if(a * x + b * y == c && d *x + e * y == f) {
                    sb.append(x).append(" ").append(y);
                    System.out.println(sb);
                    return;
                }
            }
        }
        
    
    }
}
