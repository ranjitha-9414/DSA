package Searching.BinarySearch;

import java.util.Scanner;

public class BinarySearch5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int size = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int arr[] = new int[size];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the key to be found: ");
        int key = sc.nextInt();
        boolean resultSort = isSorted(arr);
        if(resultSort) {
             int resultSearch = binarySearch(arr, key);
            if(resultSearch!= -1) {
                System.out.println("key found at index " + resultSearch);
            }else {
                System.out.println("Key not found " + resultSearch);
            }
        } else {
            bubbleSort(arr);
            int resultSearch = binarySearch(arr, key);
            if(resultSearch!= -1) {
                System.out.println("key found at index " + resultSearch);
            }else {
                System.out.println("Key not found " + resultSearch);
            }
        }
       
        
    }
    static boolean isSorted( int[] arr) {

        for(int i =0;i<arr.length-1;i++) {
            if(arr[i]>arr[i+1]) {
                return false;
            }
            
        }
        return true;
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

    static  int binarySearch(int[] arr, int key) {
        int left = 0;
        int right = arr.length-1;
        while(left<=right){
            int mid = (left+right)/2;
            if(arr[mid] == key) {
               
                return mid;
            }
            else if(key<arr[mid]) {
                right = mid -1;
            } else if(key>arr[mid]) {
                left = mid+1;
            }
        }
        return -1;
    }
}

