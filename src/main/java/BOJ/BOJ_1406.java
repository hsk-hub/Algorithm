package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.StringTokenizer;

public class BOJ_1406 {
    public static void main(String[] args) throws IOException {
        //영어소문자만 입력 최대 600,000글자
        //커서는 첫번째 문자의 왼쪽,마지막문자의 오른쪽, 모든 연속된 두 문자 사이 위치
        //길이가 L인 문자열인 경우 커서가 위치할 곳 L+1가지 경우가 있다.
        // L: 커서 왼쪽 한칸이동(문장의 맨앞의 경우 무시
        // D: 커서 오른쪽 한칸이동(문장의 맨뒤인 경우 무시
        // B: 커서를 오른쪽으로 한칸이동(커서가 문자의 맨앞인 경우 무시),실제로 데이터 삭제는 x
        // P $: $라는 문자를 커서 왼쪽에 추가
        // 입력
        // 첫째줄: 문자열, 길이 N, 영어소문자, 100,000이하
        // 둘째줄: 입력할 명령어의 개수
        // 셋째줄: M개의 줄에 걸쳐 명령어가 순서대로 주어짐
        // 초기 커서는 문장의 맨뒤쪽에 위치

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int m = Integer.parseInt(br.readLine());

        LinkedList<Character> list = new LinkedList<>();
        for(char ch : s.toCharArray()) {
            list.add(ch);}
        ListIterator<Character> cursor = list.listIterator(list.size());

        while(m-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            char cmd = st.nextToken().charAt(0);

            if (cmd == 'L') {
                if(cursor.hasPrevious()) cursor.previous();
            } else if(cmd == 'R') {
                if(cursor.hasNext()) cursor.next();
            } else if(cmd == 'B'){
                if(cursor.hasPrevious()) {
                    cursor.previous();
                    cursor.remove();
                }

            } else if (cmd == 'p') {
                char x = st.nextToken().charAt(0);
                cursor.add(x);
            }


        }
        StringBuilder sb = new StringBuilder();
        for (char ch : list) sb.append(ch);
        System.out.println(sb);
    }
}
