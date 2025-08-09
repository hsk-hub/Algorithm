package org.example;

import java.io.*;
import java.util.*;
public class Move_in_direction {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = 0;
        int y = 0;
        //N:y+1, E:x+1,S:y-1. W:x-1
        int[] dx = {0,1,0,-1};
        int[] dy = {1,0,-1,0};
        for(int i =0; i<n; i++){
            st = new StringTokenizer(br.readLine());
            char v = st.nextToken().charAt(0);
            int distance = Integer.parseInt(st.nextToken());

            int dir;
            if (v == 'N'){
                dir = 0;
            } else if (v == 'E'){
                dir = 1;
            } else if (v == 'S'){
                dir = 2;
            } else {
                dir = 3;
            }

            x = x + dx[dir]*distance;
            y = y + dy[dir]*distance;
        }

        bw.write(x + " " + y);
        bw.flush();
        bw.close();
        br.close();
    }
}
