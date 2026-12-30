import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    
    public static void main(String[] args) throws IOException {
       

        int[] arr = new int[9];
        int sum = 0;
        for(int x = 0; x<9;x++) { // x는 양의 수
              int a = Integer.parseInt(br.readLine());
              sum += a;
              arr[x] = a;
        }

       

        int frist = 0;
        int second = 0;
        for(int i = 0; i<9;i++) {
            for(int j = i+1;j<9;j++) {
                if(sum - (arr[i] + arr[j]) == 100) {
                    frist = arr[i];
                    second = arr[j];
                    break;
                }
            }
        }

        Arrays.sort(arr);

        for(int i = 0; i<9;i++) {
            if(arr[i] != frist && arr[i] != second) {
                System.out.println(arr[i]);
            }
            
        }

    }
}
