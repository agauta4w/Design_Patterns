package org.example.dsa.sorting;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {

        int[] arr = {9,55,6,14,54,1};
        int result =getMaxIndex(arr,0, arr.length);
        //System.out.println(result);

        selectionSort(arr);
        System.out.println(Arrays.toString(arr));

    }
    static int[] saelectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            int last = arr.length - i - 1;
            int maxIndex = getMaxIndex(arr, 0, last + 1);

            swap(arr, maxIndex, last);
        }

        return arr;
    }
    static  void selectionSort(int[] arr) {

        for(int i =0; i < arr.length; i++){
            int last = arr.length - i - 1;
           int maxIndex = getMaxIndex(arr,0, last+1);
           swap(arr,maxIndex,last);
        }
    }

    private static int getMaxIndex(int[] arr, int start, int end ){
        int maxIndex = start;
        for(int i =start+1 ; i < end; i++){
            if(arr[i] > arr[maxIndex]){
                 maxIndex = i;
            }
        }
        return maxIndex;
    }

    private static void swap(int[] arr, int first , int last){

        int tem = arr[last];
        arr[last] = arr[first];
        arr[first] = tem;
    }

}
