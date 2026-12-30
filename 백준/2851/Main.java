import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
        // StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[10];

        int sum = 0;
        int index = 0;

        for(int i = 0; i<10;i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        for(int i = 0; i<10;i++) {
            sum += arr[i];

            if(sum >= 100) {
                index = i;
                break;
            }
        }

        int before = sum - arr[index]; // 100을 넘었을때 시점을 계산한다.

        if(100 - before < sum - 100) {
            System.out.println(before);
        } else {
            System.out.println(sum);
        }
        
    }
}
