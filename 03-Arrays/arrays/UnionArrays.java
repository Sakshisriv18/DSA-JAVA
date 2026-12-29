
package arrays;

import java.util.Scanner;

public class UnionArrays {
    static void findUnion(int a[], int b[], int n, int m) {

        int i = 0, j = 0;

        System.out.println("Union of arrays:");

        while (i < n && j < m) {

            if (a[i] < b[j]) {

                if (i == 0 || a[i] != a[i - 1]) {
                    System.out.print(a[i] + " ");
                }
                i++;
            }

            else if (a[i] > b[j]) {

                if (j == 0 || b[j] != b[j - 1]) {
                    System.out.print(b[j] + " ");
                }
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

        while (i < n) {

            if (i == 0 || a[i] != a[i - 1]) {
                System.out.print(a[i] + " ");
            }
            i++;
        }

        while (j < m) {

            if (j == 0 || b[j] != b[j - 1]) {
                System.out.print(b[j] + " ");
            }
            j++;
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

        findUnion(a, b, n, m);

        sc.close();
    }
}
