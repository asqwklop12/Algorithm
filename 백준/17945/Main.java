import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        for(int x = -1000; x<= 1000;x++) {
            int result = x * x + 2 * a * x + b; 

            if(result == 0) {
                sb.append(x).append(" ");
            }
        }

        System.out.println(sb.toString());

    }
}
