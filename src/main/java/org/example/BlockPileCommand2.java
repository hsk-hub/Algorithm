package org.example;

import java.util.*;
import java.io.*;
public class BlockPileCommand2 {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[] blocks = new int[N+1];
        int max = 0;
        while(K>0){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            for (int i = a; i <= b; i++) {
                blocks[i] += 1;
            }
            K--;
        }

        for (int i = 0; i < N+1; i++) {
            if(blocks[i] > max){
                max = blocks[i];
            }
        }
        bw.write(max+"\n");
        bw.flush();
        bw.close();
        br.close();
    }
}
