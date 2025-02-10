package educative.hackingcoding;

import java.util.Arrays;

public class RotatedArray {


    static void rotatearray(int [] arr , int start , int end){
         
        while(start<end){

            int temp =  arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }

    }


    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,6,7};

        int numrotate = 2;

        rotatearray(arr, 0, numrotate-1);
        rotatearray(arr, numrotate, arr.length-1);
        rotatearray(arr, 0, arr.length-1);

        System.out.println(Arrays.toString(arr));


        
    }


    
}
