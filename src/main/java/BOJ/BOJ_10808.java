package BOJ;

import java.io.*;

public class BOJ_10808 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int[] alpha = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i);
            alpha[ch-97]++;
        }

        for (int i = 0; i < 26; i++) {
            System.out.print(alpha[i]+" ");
        }
    }

}
