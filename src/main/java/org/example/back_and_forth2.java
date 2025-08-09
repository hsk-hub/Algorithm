package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class back_and_forth2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] line = new int[4000];
        int center = 2000;

        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            char dir = sc.next().charAt(0);

            if (dir == 'L') {

                for (int j = 1; j <= x; j++) {
                    line[center - j]++;
                }
            } else if (dir == 'R') {

                for (int j = 0; j < x; j++) {
                    line[center + j]++;
                }
            }
        }

        int count = 0;
        for (int i = 0; i < 4000; i++) {
            if (line[i] >= 2) {
                count++;
            }
        }
        System.out.println(count);
    }

}
