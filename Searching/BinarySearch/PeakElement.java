package Searching.BinarySearch;
import java.util.Scanner;

public class PeakElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int size = sc.nextInt();
        System.out.println("Enter the array elements: ");
        int arr[] = new int[size];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The peak element is found at index " + peakElement(arr) );
    }
    static int peakElement(int[] arr) {
        int low =0;
        int high = arr.length-1;
        while (low < high) {
            int mid = (low+high)/2;
            if(arr[mid] <arr[mid+1] ) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}
