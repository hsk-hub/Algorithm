package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class BOJ_10773 {
    public static void main(String[] args) throws IOException {
        //0인 경우 가장 최근에 작성한 수를 삭제
        //모든 수의 합

        Stack<Integer> stack = new Stack<Integer>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        while (n-- > 0) {
            int num = Integer.parseInt(br.readLine());

            if(num == 0){
                stack.pop();
            } else {
                stack.push(num);
            }
        }

        int sum = 0;
        for (int x : stack) {
            sum += x;
        }
        System.out.println(sum);
    }
}
