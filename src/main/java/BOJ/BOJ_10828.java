package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

public class BOJ_10828 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        Stack<Integer> stack = new Stack<Integer>();


        while (n-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String s = st.nextToken();

            if(s.equals("push")){
                int add = Integer.parseInt(st.nextToken());
                stack.push(add);
            }else if(s.equals("pop")){
                if(!stack.isEmpty()){
                    System.out.println(stack.pop());
                } else {
                    System.out.println("-1");
                }
            }else if(s.equals("empty")){
                if(stack.isEmpty()){
                    System.out.println("1");
                } else {
                    System.out.println("0");
                }
            }else if(s.equals("top")){
                if(stack.isEmpty()){
                    System.out.println("-1");
                }else{
                    System.out.println(stack.peek());
                }
            } else if (s.equals("size")) {
                System.out.println(stack.size());
            }
        }
    }
}
