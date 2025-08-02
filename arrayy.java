import java.lang.reflect.Array;
import java.util.*;

public class arrayy {

    public void aray(){
        Scanner scan = new Scanner(System.in);
        int[] arr = new int[5];
        // (or)
        // int[] arr = {2,3,4,5,6,8,7};
        System.out.println("Enter any 5 numbers :");

        for(int i = 0;i < arr.length;i++){
            arr[i] = scan.nextInt();
        }

        for(int num : arr){
            System.out.print(num + " ");
        }
        System.out.println();
        // Another method to print
        System.out.print(Arrays.toString(arr));
    }

    public void twodarray(){
        Scanner scan = new Scanner(System.in);
        int row,col;

        System.out.println("Enter the numbers :");

        int[][] arr = new int[3][3];
        for( row= 0;row <arr.length;row++){
            for(col=0;col < arr[row].length; col++){
                arr[row][col] = scan.nextInt();
            }
        }

//        for( row= 0;row <arr.length;row++) {
//            for (col = 0; col < arr[row].length; col++) {
//                System.out.print(arr[row][col] + " ");
//            }
//            System.out.println();
//        }

        for(int[] a : arr){
            System.out.println(Arrays.toString(a));
        }
    }

    public void maxnum(){
        int[] ar = {2,4,68,85,3};
        System.out.println(max(ar));
    }

    public int max(int[] ar){
        int maxi = ar[0];

        for(int i =1;i <ar.length;i++){
            if(ar[i] > maxi){
                maxi = ar[i];
            }
        }
        return maxi;
    }

    public void reverse(int[] a){
        int start = 0;
        int end = a.length-1;
        int temp;

        while(start < end){

            temp = a[start];
            a[start] = a[end];
            a[end] = temp;

            start++;
            end--;
        }

        for(int num : a){
            System.out.print(num+" ");
        }
    }

    public static void main(String[] args) {
        arrayy array = new arrayy();

        int[] arr = {1,34,2,355,22};
        // array.aray();
        // array.twodarray();
        // array.maxnum();
        array.reverse(arr);
    }
}

