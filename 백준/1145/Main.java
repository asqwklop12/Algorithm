import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[5];

        for(int i = 0; i < 5; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int n = 0;
        while(true) {
            n++;
            for(int i = 0; i < 5; i++) {
               for(int j = i+1;j<5;j++) {
                for(int k = j+1;k<5;k++) {
                   if(n % arr[i] == 0 && n % arr[j] == 0 && n % arr[k] == 0) {
                       System.out.println(n);
                       return;
                   }
                }
            }
         }
       }
    
    }
}
