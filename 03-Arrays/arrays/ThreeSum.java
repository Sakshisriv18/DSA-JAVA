package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ThreeSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        boolean found = false;

        for (int i = 0; i < n - 2; i++) {

            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = a[i] + a[left] + a[right];

                if (sum == 0) {

                    System.out.println(
                        a[i] + " " + a[left] + " " + a[right]
                    );

                    found = true;

                    left++;
                    right--;

                    while (left < right && a[left] == a[left - 1]) {
                        left++;
                    }

                    while (left < right && a[right] == a[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        if (!found) {
            System.out.println("No triplets found");
        }

        sc.close();
    }
}
