package Sorting.SelectionSort;

import java.util.Arrays;
import java.util.Scanner;

public class DescendingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr= new int[sc.nextInt()];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array Before Sorting: " + Arrays.toString(arr));
        selectionSort(arr);
        System.out.println("Array after Sorting: " + Arrays.toString(arr));
    }
    static void selectionSort(int[] arr) {
        int n =arr.length;
        for(int i =0;i<n-1;i++) {
            int max = arr[i];
            int maxIndex = i;
            for(int j =i+1;j<n;j++) {
                if(arr[j] > max) {
                    max = arr[j];
                    maxIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }
}
