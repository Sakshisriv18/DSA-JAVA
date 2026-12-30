package arrays;

import java.util.Scanner;

public class RearrangeBySign {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size (even): ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] result = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int pos = 0;
        int neg = 1;

        for (int i = 0; i < n; i++) {

            if (arr[i] >= 0) {
                result[pos] = arr[i];
                pos += 2;
            } else {
                result[neg] = arr[i];
                neg += 2;
            }
        }

        System.out.println("Rearranged array:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}