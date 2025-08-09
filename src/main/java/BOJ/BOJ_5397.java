package BOJ;

import java.io.*;
import java.nio.Buffer;
import java.util.LinkedList;
import java.util.ListIterator;

public class BOJ_5397 {
    public static void main(String[] args) throws IOException {
        //키보드를 누른 명령 모두 기록
        //알파벳 대소문자,숫자,백스페이스(-),화살표(<,>)
        //입력한 순서대로 문자열 (<=1,000,000)

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());

        while(n-- > 0){
            LinkedList<Character> list = new LinkedList<>();
            ListIterator<Character> cursor = list.listIterator();
            String st = br.readLine();

            for (int i = 0; i < st.length() ; i++) {
                char ch = st.charAt(i);

                if(ch == '<'){
                    if(cursor.hasPrevious()){
                        cursor.previous();
                    }
                } else if(ch == '>'){
                    if(cursor.hasNext()){
                        cursor.next();
                    }
                } else if(ch == '-'){
                    if(cursor.hasPrevious()){
                        cursor.previous();
                        cursor.remove();
                    }
                } else {
                    cursor.add(ch);
                }

            }
            for(char ch : list){
                bw.write(ch);
            }
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}
