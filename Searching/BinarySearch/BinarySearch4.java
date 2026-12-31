package Searching.BinarySearch;
import java.util.Scanner;

public class BinarySearch4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of an array: ");
        int size = sc.nextInt();
        System.out.println("Enter data to the array: ");
        String arr[] = new String[size];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.next();
        }
        System.out.println("Enter the key to be find: ");
        String key = sc.next();
        boolean resultSort = isSorted(arr);
        if(resultSort) {
            int index = binarySearch(arr, key);
            if(index !=-1) {
                System.out.println("Key found at index " + index);
            } else {
                System.out.println("Key not found " + index);
            }
        } else {
            System.out.println("Array is not sorted. Binary Search cannot happen");
        }
    }
    static  boolean isSorted(String[] arr) {
        for(int i =0;i<arr.length-1;i++) {
            if(arr[i].compareTo(arr[i+1]) >0) {
                return false;
            }
        }
        return  true;
    }
    static  int binarySearch(String[] arr, String key) {
        int left =0;
        int right = arr.length-1;
        while(left<=right) {
            int mid = (left + right)/2;
            if(key.equals(arr[mid])) {
                return mid;
            } else if(key.compareTo(arr[mid]) < 0) {
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        return -1;
    }
}
