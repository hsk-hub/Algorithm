package org.example;

import java.util.Scanner;

public class quadrangle1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] y1 = new int[n];
        int[] x2 = new int[n];
        int[] y2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            y1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
            y2[i] = sc.nextInt();
        }
        int count = 0;
        boolean[][] line = new boolean[201][201];
        for (int i = 0; i < n; i++) {
            for (int x = x1[i]+100; x < x2[i]+100; x++) {
                for(int y = y1[i]+100; y < y2[i]+100; y++) {
                    line[x][y] = true;
                }
            }
        }

        for (int i = 0; i < 201; i++) {
            for (int j = 0; j < 201; j++) {
                if (line[i][j] == true) {
                    count++;
                }
            }
        }
        System.out.println(count);
        
    }
}
