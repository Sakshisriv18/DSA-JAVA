package arrays;

import java.util.Scanner;

public class LeadersArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[n - 1];

        System.out.println("Leaders in array:");

        System.out.print(max + " ");

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] >= max) {
                max = arr[i];
                System.out.print(max + " ");
            }
        }

        sc.close();
    }
}