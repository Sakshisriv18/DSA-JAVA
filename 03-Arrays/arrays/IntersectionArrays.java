
package arrays;

import java.util.Scanner;

public class IntersectionArrays {
    static void findIntersection(int a[], int b[], int n, int m) {

        int i = 0, j = 0;

        System.out.println("Intersection of arrays:");

        while (i < n && j < m) {

            if (a[i] < b[j]) {
                i++;
            }

            else if (a[i] > b[j]) {
                j++;
            }

            else {

                if (i == 0 || a[i] != a[i - 1]) {
                    System.out.print(a[i] + " ");
                }

                i++;
                j++;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter first sorted array:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();

        int b[] = new int[m];

        System.out.println("Enter second sorted array:");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        findIntersection(a, b, n, m);

        sc.close();
    }
}
