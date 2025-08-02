import com.sun.security.jgss.GSSUtil;

import java.util.Arrays;

public class searches {

    static int linear(int[] arr,int target){
        // Q .find if 22 exists in arr or not (print the index)

        for(int i = 0;i < arr.length;i++){
            int ini = arr[i];
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }

    static boolean stringLinear(String str, char c){
        if(str.length() == 0){
            return false;
        }
        for(int i=0;i < str.length();i++) {
            if (c == str.charAt(i)){
                return true;
            }
        }
        return false;
    }

    static void findmin(){

    }

    static int min(int[] arr){
        int element = arr[0];

        for(int i = 1;i < arr.length;i++){
            if(arr[i] < element ){
                element = arr[i];
            }
        }
        return element;
    }

    static int[] findin2d(int[][] arr,int target){

        for(int row = 0;row < arr.length;row++){
            for(int col = 0;col < arr[row].length;col++){
                if(arr[row][col] == target){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};

    }

//    static int maxin2d(int[][] arr){
//        for(int row = 0;row < arr.length;row++){
//            for(int col = 0;col < arr[row].length;col++){
//                int element = arr[row][col];
//
//                if(arr[row][col] > element){
//                    element = arr[row][col];
//
//                }
//            }
//        }
//        return element;
//
//    }

    static int maxin2d(int[][] arr){
        int element = arr[0][0];

        for(int row = 1;row < arr.length;row++){
            for(int col = 1;col < arr[row].length;col++){

                if(arr[row][col] > element){
                    element = arr[row][col];
                }
            }
        }
        return element;

    }

    public static void main(String[] args) {
        int[] num = {21,3,5,53,22,13};
        // int ans = linear(num,5);

        // System.out.println(ans);
        System.out.println();
        String st = "Lucky";
        char ch = 'L';
        // boolean anss = stringLinear(st,ch);
        // System.out.println(anss);

        System.out.println();

        // int val = min(num);
        // System.out.println("Minimum number is : "+val);

        System.out.println();

        int[][] ar = {{1223,32,12,3},{32,34,545,12,1},{23,45},{65}};
        int target = 12;

        // int[] ansa = findin2d(ar,target);

        // System.out.println(Arrays.toString(ansa));

        System.out.println();

        int ann = maxin2d(ar);
        System.out.println(ann);

    }
}
