import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
       StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int K = Integer.parseInt(st.nextToken());
        

        int count = 0;

        for(int i = 1; i<=N;i++) {
            for(int j= 1;j<=M;j++) {
                if(i == j *2) {
                    if(i+j <= M+N - K) {
                        count++;
                    }   
                }
            }
        }
        System.out.println(count);
    }
}
