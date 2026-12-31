package Sorting.BubbleSort;

import java.util.Scanner;

public class DescendingOrder {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        float[] arr = new float[n];
        for(int i =0;i<arr.length;i++) {
            arr[i] = sc.nextFloat();
        }

        bubbleSort(arr);
        for(float i: arr) {
            System.out.println(i + " ");
        }
    }
    static  void bubbleSort(float[] arr) {
        int n = arr.length;
        for(int i =0;i<=n-2;i++) {
            for(int j =0;j<=n-i-2;j++) {
                if(arr[j] < arr[j+1]) {
                    float temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
    }

}
}
