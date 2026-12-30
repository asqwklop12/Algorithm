import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
       

        int n = Integer.parseInt(br.readLine());
        
        int count = 0;

        for(int A = 1;A<=500;A++) {
            for(int B = 1;B<=500;B++) {
                if ((A * A) == (B * B) + n) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
