package BOJ;

import java.io.*;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.StringTokenizer;

public class BOJ_1158 {
    public static void main(String[] args) throws IOException {
        //5000이하이기에 O(N^2)가능 , 배열, 연결리스트로 문제 풀 수 있음
        //1부터 N번까지 N명 원
        //양의 정수 K(<=N)번째 사람을 제거
        //한사람이 제거되면 남은 사람들로 원을 따라 이 과정 진행
        //N명 모두 제거 될때까지 반복
        //원에서 제거되는 순서를 (N,K)-요세푸스 순열
        //(7,3)의 경우 <3,6,2,7,5,1,4>

        //1~N까지 순서대로 나열하고 K값을 기준으로 하나씩 제거 하며 이 값을 배열에 저장 or 출력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        LinkedList<Integer> result = new LinkedList<>();
        LinkedList<Integer> list = new LinkedList<>();
        //리스트에 값 초기화
        for (int i = 1; i <= N; i++) {
            list.add(i);
        }
        ListIterator<Integer> listIterator = list.listIterator();
        //실질적인 알고리즘 풀이
        while(!(list.isEmpty())){
            for (int i = 0; i < K; i++) {
                if(!(listIterator.hasNext())){
                    listIterator = list.listIterator();
                }
                listIterator.next();
            }
                int removed = listIterator.previous();
                result.add(removed);
                listIterator.next();
                listIterator.remove();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        for (int i = 0; i < result.size(); i++) {
            sb.append(result.get(i));
            if (i != result.size() - 1) sb.append(", ");
        }
        sb.append(">");
        System.out.println(sb);

    }
}
