package org.example;

import java.util.Scanner;

public class MaxLine {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] start = new int[n];
        int[] end = new int[n];
        int[] line = new int[101];

        for(int i = 0; i < n; i++){
            start[i] = scan.nextInt();
            end[i] = scan.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = start[i]; j <= end[i]; j++) {
                line[j]++;
            }
        }

        int max = 0;
        for (int i = 0; i < 101; i++) {
            if (line[i] > max) {
                max = line[i];
            }
        }
        System.out.println(max);
    }

}
