package Patterns;
import java.util.*;
public class AllPatterns {
    public static void pattern1(int n){
        for(int i = 0 ; i < n ; i ++){
            for(int j = 0 ; j < n ; j ++){
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
    public static void pattern2(int n){
        for(int i = 0 ; i < n ; i ++){
            for(int j = 0 ; j <= i ; j ++){
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
    public static void pattern3(int n){
        for(int i = 1 ; i <= n ; i ++){
            for(int j = 1 ; j <= i ; j ++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void pattern4(int n){
        for(int i = 1 ; i <= n ; i ++){
            for(int j = 1 ; j <= i ; j ++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
    public static void pattern5(int n){
        for(int i = 0 ; i < n ; i ++){
            for(int j = 0 ; j < n - i ; j ++){
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
    public static void pattern6(int n){
        for(int i = 0 ; i < n ; i ++){
            for(int j = 1 ; j <= n - i ; j ++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void pattern7(int n){
        for(int i = 0 ; i < n ; i ++){
            //Printing Space
            for(int j =0 ; j < n - i - 1 ; j ++){
                System.out.print(" ");
            }
            //Printing Stars
            for(int j = 0 ; j < 2*i+1 ; j ++){
                System.out.print("*");
            }
            for(int j = 0 ; j < n - i - 1 ; j ++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void pattern8(int n){
        for(int i = 0 ; i < n ; i ++){
            //Printing Space
            for(int j =0 ; j < i ; j ++){
                System.out.print(" ");
            }
            //Printing Stars
            for(int j = 0 ; j < 2*n - (2 * i + 1) ; j ++){
                System.out.print("*");
            }
            for(int j = 0 ; j < i ; j ++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void pattern9(int n){
        //combine both pattern 7 and pattern 8
    }
    public static void pattern10(int n){
        for(int i = 1 ; i <= 2 * n - 1 ; i ++){
            int stars = i;
            if(i > n){
                stars = (2 * n) - i;
            }
            for(int j = 1 ; j <= stars ; j ++){
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void pattern11(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {

                if ((i + j) % 2 == 0) {
                    System.out.print("1 ");
                }
                else {
                    System.out.print("0 ");
                }
            }

            System.out.println();
        }
    }

    public static void pattern12(int n) {

        for (int i = 0; i < n; i++) {

            // Left increasing numbers
            for (int j = 1; j <= i + 1; j++) {
                System.out.print(j);
            }

            // Middle spaces
            for (int j = 0; j < 2 * (n - i - 1) + 1; j++) {
                System.out.print(" ");
            }

            // Right decreasing numbers
            for (int j = i + 1; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }

    public static void pattern13(int n) {

        int num = 1;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {

                System.out.print(num + " ");
                num++;

            }

            System.out.println();
        }
    }

    public static void pattern14(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {

                System.out.print((char)('A' + j) + " ");

            }

            System.out.println();
        }
    }

    public static void pattern15(int n) {

        for (int i = 0; i < n; i++) {

            for (char ch = 'A'; ch < 'A' + n - i; ch++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }


    public static void pattern16(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print((char)('A' + i) + " ");
            }

            System.out.println();
        }
    }


    public static void pattern17(int n) {

        for (int i = 0; i < n; i++) {

            // Increasing alphabets
            for (char ch = 'A'; ch <= 'A' + i; ch++) {
                System.out.print(ch);
            }

            // Decreasing alphabets
            for (char ch = (char) ('A' + i - 1); ch >= 'A'; ch--) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }


    public static void pattern18(int n) {

        for (int i = 0; i < n; i++) {

            for (char ch = (char) ('A' + n - i - 1); ch <= 'D'; ch++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }
    public static void pattern19(int n){
        int half = n / 2;

        for (int i = 0; i < n; i++) {
            int row = (i < half) ? i : n - 1 - i;   // bottom half mirrors the top half

            int stars  = half - row;   // stars on EACH side
            int spaces = 2 * row;      // gap in the middle

            System.out.println("*".repeat(stars) + " ".repeat(spaces) + "*".repeat(stars));
        }
    }

    public static void pattern20(int n) {

        // Upper half
        for (int i = 1; i <= n; i++) {

            // Left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Middle spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }

            // Right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {

            // Left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Middle spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }

            // Right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }


    public static void pattern21(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (i == 0 || i == n - 1 ||
                        j == 0 || j == n - 1) {

                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }

    public static void pattern22(int n) {

        int size = 2 * n - 1;

        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                int top = i;
                int left = j;
                int bottom = size - 1 - i;
                int right = size - 1 - j;

                int min = Math.min(
                        Math.min(top, bottom),
                        Math.min(left, right)
                );

                System.out.print((n - min) + " ");
            }

            System.out.println();
        }
    }
















    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {

            int n = sc.nextInt();

            //pattern1(n);
            //pattern2(n);
            //pattern3(n);
            //pattern4(n);
            //pattern5(n);
            //pattern6(n);
            //pattern7(n);
            //pattern8(n);
            //pattern9(n);
            //pattern10(n);
            //pattern11(n);
            //pattern12(n);
            //pattern13(n);
            //pattern14(n);
            //pattern15(n);
            //pattern16(n);
            //pattern17(n);
            //pattern18(n);
            //pattern19(n);
            //pattern20(n);
            //pattern21(n);
            pattern22(n);
        }
        sc.close();
    }
}
