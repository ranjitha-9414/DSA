package Sorting.BubbleSort;

import java.util.*;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int size = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int arr[] = new int[size];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array before Sorting: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("Array after sorting: " + Arrays.toString(arr));
    }
    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for(int i =0;i<=n-2;i++) {
            for(int j =0;j<=n-i-2;j++) {
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
}
