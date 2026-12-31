package Sorting.BubbleSort;
import java.util.*;

public class BubbleSort1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        int size = sc.nextInt();
        System.out.println("Enter the data to the array: ");
        String arr[] = new String[size];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.next();
        }
        System.out.println("Array before Sorting: " + Arrays.toString(arr));
        bubbleSort(arr);
        System.out.println("Array after sorting: " + Arrays.toString(arr));
    }
    static void bubbleSort(String[] arr) {
        int n = arr.length;
        for(int i =0;i<=n-2;i++) {
            for(int j =0;j<=n-i-2;j++) {
                if(arr[j].compareTo(arr[j+1]) >0) {
                    String temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
}

