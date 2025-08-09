package org.example;
import java.util.*;
import java.io.*;
public class MaxStackSection {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int[] blocks = new int[n+201];

        int max = 0;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken())+101;
            int x2 = Integer.parseInt(st.nextToken())+101;

            for (int j = x1; j < x2; j++) {
                blocks[j]++;
            }
        }
        for(int i = 0; i < n+201; i++) {
            if(blocks[i]>max ){
                max = blocks[i];
            }
        }
        bw.write(max+"\n");
        bw.flush();
        bw.close();
        br.close();
    }
}
