package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class BOJ_3273 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[100001];//배열 크기 문제에 맞게
        int[] nums = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(st.nextToken());//두번째 입력받는 n값은 배열에 저장
        }
        int x = Integer.parseInt(br.readLine());

        int count = 0;
        for (int i = 0; i < n; i++) {
            int a = nums[i];//n에 있는 값들을 꺼낸다.
            // ai < aj 순이기에 음수가 되는 경우는 j가 더작은 경우 -> 고려하지 않아도된다
            if(x-a > 0 && arr[x-a] > 0 ){
                count++;
            }
            arr[a]++;
        }
        System.out.println(count);
    }
}
