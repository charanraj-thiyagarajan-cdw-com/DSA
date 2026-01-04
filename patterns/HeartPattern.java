package patterns;

import java.util.Scanner;

public class HeartPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the value of n: ");
            int n = scanner.nextInt();

           
            for (int i = n / 2; i <= n; i += 2) {
                for (int j = 1; j < n - i; j += 2)
                    System.out.print(" ");
                for (int j = 1; j <= i; j++)
                    System.out.print("*");
                for (int j = 1; j <= n - i; j++)
                    System.out.print(" ");
                for (int j = 1; j <= i; j++)
                    System.out.print("*");
                System.out.println();
            }
            // 0 19
            // 1 17
            // 2 15
            // 3 13
            // 4 11
            // 5 9
            // 6 7
            // 7 5
            // 8 3
            // 9 1
            // for (int i = n; i > 0; i--) {
            //     for (int j = 1; j <= n-i; j++)
            //         System.out.print(" ");
            //     for (int j = i*2-1; j > 0; j--)
            //         System.out.print("*");
            //     System.out.println();
            // }
            for(int i=0;i<n;i++){
                for(int j=0;j<i;j++){
                    System.out.print(" ");
                }
                for(int j=2*(n-i)-1;j>0;j--){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
