package BOJ;

import java.io.*;
import java.util.Stack;
import java.util.StringTokenizer;

public class BOJ_2493 {
    public static void main(String[] args) throws IOException {
        //일직선위 N개의 높이가 다른 탑을 왼쪽부터 오른쪽 방향으로 세움
        //탑의 레이저는 지표면과 평행하게 수평직선의 왼쪽방향으로 발사
        //하나의 탑에서 발사된 레이저 신호는 가장 먼저 만나는 단하나의 탑에서만 수신
        //높이 6,9,5,7,4 주어진 탑순서의 반대방향(왼쪽)으로 동시에 레이저 발사
        //높이가 4인 다섯번째 탑에서 발사한 레이저는 높이가 7인 네번째 탑이 수신
        //높이가 7인 네번째 탑의 신호는 높이가 9인 두번째 탑

        //모든 탑은 레이저를 송신, 왼쪽방향으로 자신보다 높은 탑이 수신받음
        //배열을 이용하는게 더 쉬울 것 같은데..?

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            stack.push(Integer.parseInt(st.nextToken()));
            for (int j = stack.size()-1; j >= 0 ; j--) {
                if (stack.get(j)>stack.peek()){
                    arr[i] = j+1;
                    break;
                }
            }
        }

//        for (int i = 0; i < n; i++) {
//            stack.push(Integer.parseInt(st.nextToken()));
//        }
//
//        //알고리즘
//        while(n-->0) {
//
//            for (int i = stack.size()-1; i >= 0; i--) {
//
//                if(stack.peek() < stack.get(i)) {
//                    arr[stack.size()-1] = i+1;
//                    stack.pop();
//                    break;
//                }
//
//            }
//        }

        for(int x:arr){
            bw.write(x+" ");
    }

        bw.flush();
        bw.close();
        br.close();
}}
