package org.example;

import java.util.Scanner;

public class DateTimetoDateTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        // Please write your code here.
        int day = 11;
        int hour = 11;
        int min = 11;
        int count = 0;

        if (A == 11 && (B < 11 || (B == 11 && C < 11)) || A < 11) {
            count = -1;

        } else {
            while (!(A == day && B == hour && C == min)) {

                min++;
                if (min >= 60) {
                    hour++;
                    min = 0;
                }
                if (hour >= 24) {
                    day++;
                    hour = 0;
                }
                count++;
            }
        }
        System.out.println(count);
    }
}