package org.example;

import java.util.Scanner;

public class AreaOfNon_overlapping_rectangles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ax1 = sc.nextInt()+1000;
        int ay1 = sc.nextInt()+1000;
        int ax2 = sc.nextInt()+1000;
        int ay2 = sc.nextInt()+1000;
        int bx1 = sc.nextInt()+1000;
        int by1 = sc.nextInt()+1000;
        int bx2 = sc.nextInt()+1000;
        int by2 = sc.nextInt()+1000;
        int mx1 = sc.nextInt()+1000;
        int my1 = sc.nextInt()+1000;
        int mx2 = sc.nextInt()+1000;
        int my2 = sc.nextInt()+1000;

        int[][] line = new int[2001][2001];

        for (int x = ax1; x < ax2; x++) {
            for (int y = ay1; y < ay2; y++) {
                line[x][y] = 1;
            }
        }

        for (int x = bx1; x < bx2; x++) {
            for (int y = by1; y < by2; y++) {
                line[x][y] = 2;
            }
        }

        for (int x = mx1; x < mx2; x++) {
            for (int y = my1; y < my2; y++) {
                line[x][y] = 3;
            }
        }
        int count = 0;
        for (int i = 0; i < 2001; i++) {
            for (int j = 0; j < 2001; j++) {
                if (line[i][j] == 1 || line[i][j] == 2) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
