import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
       

        int n = Integer.parseInt(br.readLine());
        
        int count = 0;

        for(int x = 1;x<=n;x++) {
            for(int y = 1;y<=n;y++) {
                for(int z =1;z<=n;z++) {
                    if(x + y + z != n) continue;
                    if(x < y + 2) continue;
                    if(z %2 != 0) continue;

                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
