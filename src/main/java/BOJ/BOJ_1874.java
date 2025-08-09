package BOJ;

import java.io.*;
import java.util.ArrayList;
import java.util.Stack;

public class BOJ_1874 {
    public static void main(String[] args)throws IOException {
        //스택으로 수열 만들기
        //push하는 순서 반드시 오름차순
        //임의의 수열이 주어졌을떄 스택을 이용해 수열을 만들 수 있는지
        //어떤순서로 push,pop해야하는지 계산
        //push+, pop- 불가능한경우 NO
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        Stack<Integer> stack = new Stack<>();
        ArrayList<Character> ch = new ArrayList<>();
        //입력값 배열에 저장
        int[] arr = new int[n];
        int max = 0;
        int check = 0;

        //입력값 배열에 저장
        for (int i = 0; i < n; i++) {
            int a = Integer.parseInt(br.readLine());
            arr[i] = a;
            if(arr[i] > max) max = arr[i];
        }
        int idx = 0;
        //배열에 저장된 값과 오름차순으로 stack에 저장되는 값 비교
            for (int i = 1; i <= max; i++) {
                stack.push(i);
                ch.add('+');



                while(!stack.empty() && arr[idx] == stack.peek() ){
                    stack.pop();
                    idx++;
                    ch.add('-');
                }
            }

        if(!stack.empty() && stack.peek() > arr[idx]){
            check = 1;
        }
        if(check == 1){
            bw.write("NO");
        } else{
            for (char c : ch) {
                bw.write(c + "\n");
            }
        }

        bw.flush();
        bw.close();
        br.close();
    }

}

