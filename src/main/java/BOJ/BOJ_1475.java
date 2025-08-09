package BOJ;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BOJ_1475  {
    public static void main(String[] args) throws IOException {
        //1세트 0~9번
        //필요한 세트의 개수의 최소값(6,9는 서로 뒤집어서 사용가능)
        //방번호 N <=1,000,000

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int count = 1;
        int[] set = new int[9];
        for(int i = 0; i < 10; i++){
            if(i == 9){
                set[6]++;
            } else {
                set[i] += 1;
            }
        }

        while(n > 0){
            int check = n%10;
            if(n%10 == 9){
                check = 6;
            }
            set[check]--;
            if(set[check]<0){
                count++;
                //숫자가 부족할 경우 세트1개 추가
                for(int i = 0; i < 10; i++){
                    if(i == 9){
                        set[6]++;
                    } else {
                        set[i] += 1;
                    }
                }
            }

            n/=10;
        }
        System.out.println(count);
        br.close();
    }
}
