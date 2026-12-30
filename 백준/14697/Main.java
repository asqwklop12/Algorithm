import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());

        int C = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());

        // 입력 범위 체크
        if(!(1 <= A && A <= 50 && 1 <= B && B <= 50 && 1 <= C && C <= 50 && 1 <= N && N <= 300)) {
            System.out.println(0);
            return;
        }
        // 1인실인 경우는 무조건 가능
        if(A == 1) {
            System.out.println(1);
            return;
        }

        if(B % A == 0 && C % A == 0) {
            if(N % A == 0) {
                System.out.println(1);
                return;
            }   else {
                System.out.println(0);
                return;
            }
        }



        for(int x = 0; x<=N;x++) {
            for(int y = 0; y <=N;y++) {
                for(int z = 0; z <= N;z++) {
                    if(A*x + B*y + C*z == N) {
                        System.out.println(1);
                        return;
                    }
                }
            }
        }
        System.out.println(0);

    }
}
