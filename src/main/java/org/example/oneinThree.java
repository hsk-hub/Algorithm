/*
package org.example;

import java.util.Scanner;

public class oneinThree {
    boolean in_range(int x,int y){
        return (0<=x && x<5) && (0<=y && y<5);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        // Please write your code here.
        int[] dx = new int[]{0, 1, 0, -1};
        int[] dy = new int[]{1, 0, -1, 0};

        int count = 0;

        for (int x = 0; x<n; x++) {
            for (int y = 0; y<n; y++) {
                int adjacent = 0;
                for (int dir = 0; dir<4; dir++){
                    int nx = x + dx[dir];
                    int ny = y + dy[dir];

                    if (inRange(nx,ny,n)){
                        if(arr[nx][ny]==1){
                            adjacent++;
                        }
                    }
                }
                if (adjacent>=3){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
*/
