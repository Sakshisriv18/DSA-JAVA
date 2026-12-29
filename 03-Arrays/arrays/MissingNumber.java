
package arrays;

import java.util.Scanner;

public class MissingNumber {
    static int findMissing(int arr[], int n) {

        int sum = n * (n + 1) / 2;

        for (int i = 0; i < n - 1; i++) {
            sum = sum - arr[i];
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int arr[] = new int[n - 1];

        System.out.println("Enter " + (n - 1) + " elements:");

        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = findMissing(arr, n);

        System.out.println("Missing number = " + missing);

        sc.close();
    }
}
