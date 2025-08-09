package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ_10845 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        Deque<Integer> queue = new ArrayDeque<>();

        while(n-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            String s = st.nextToken();

            if(s.equals("push")){
                int x = Integer.parseInt(st.nextToken());
                queue.offer(x);
            } else if(s.equals("pop")){
                if(!queue.isEmpty()){
                    System.out.println(queue.poll());
                } else {
                    System.out.println(-1);
                }

            } else if(s.equals("size")){
                System.out.println(queue.size());
            } else if (s.equals("empty")) {
                if(queue.isEmpty()){
                    System.out.println(1);
                } else{
                    System.out.println(0);
                }
            } else if (s.equals("front")) {
                if(queue.isEmpty()){
                    System.out.println(-1);
                } else {
                    System.out.println(queue.peek());
                }
            } else if(s.equals("back")){
                if(queue.isEmpty()){
                    System.out.println(-1);
                } else {
                    System.out.println(queue.peekLast());
                }
            }
        }

    }
}
