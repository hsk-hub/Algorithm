import java.util.Scanner;
public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] dx = new int[]{0,1,0,-1};
        int[] dy = new int[]{1,0,-1,0};
        int dir_num = 0;
        int x = 0;
        int y = 0;
        int i = 0;
        while(i < s.length()){
            if(s.charAt(i) == 'R'){
                dir_num =(dir_num + 1) % 4;
            } else if(s.charAt(i) == 'L'){
                dir_num = (dir_num + 3) % 4;
            } else {
                x += dx[dir_num];
                y += dy[dir_num];
            }
            i++;
        }
        System.out.printf("%d %d", x, y);

        /*//직진
        x += dx[dir_num];
        y += dy[dir_num];

        //우회전
        dir_num = (dir_num + 1) % 4;

        //좌회전
        dir_num = (dir_num + 3) % 4;

        //뒤돌기
        dir_num = (dir_num + 2) % 4;*/
    }
}