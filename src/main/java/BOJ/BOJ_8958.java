import java.io.*;
import java.util.*;
public class BOJ_8958 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            int count = 0;
            int sum =0;
            for(int j = 0; j < s.length(); j++){
                if( s.charAt(j) == 'O'){
                    count++;
                    sum += count;
                } else {
                    count = 0;
                }
            }
            System.out.println(sum);
        }


    }
}

