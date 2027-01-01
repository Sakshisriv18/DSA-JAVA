package arrays;

import java.util.Scanner;

public class NextPermutation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int i = n - 2;

  
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // Step 2: Find the next greater element
        if (i >= 0) {

            int j = n - 1;

            while (arr[j] <= arr[i]) {
                j--;
            }

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }


        int left = i + 1;
        int right = n - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println("Next Permutation:");

        for (int k = 0; k < n; k++) {
            System.out.print(arr[k] + " ");
        }

        sc.close();
    }
}
