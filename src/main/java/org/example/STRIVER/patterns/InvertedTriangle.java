package org.example.STRIVER.patterns;

import java.util.Scanner;

public class InvertedTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = scanner.nextInt();
        for(int i=1; i<=n; i++){
            for(int j=0; j<n-i+1; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
