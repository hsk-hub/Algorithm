package barkingdog;

public class array {
    public static void insert(int idx,int num, int[] arr, int len){
        for(int i=len;i>idx;i++){
            arr[i] = arr[i-1];
        }
        arr[idx] = num;
    }

    public static void erase(int idx,int[] arr, int len){
        for (int i = idx; i < len; i++) {
            arr[i] = arr[i+1];
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,50,40,30,70,20};
        int len = 6;

        insert(3,60,arr,len);
    }
}
