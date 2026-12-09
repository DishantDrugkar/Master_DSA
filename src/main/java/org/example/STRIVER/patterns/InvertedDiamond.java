package org.example.STRIVER.patterns;

import java.util.Scanner;

public class InvertedDiamond {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the num : ");
        int n = scanner.nextInt();

        for(int i=0; i<n; i++){
            //spaces
            for(int j=0; j<i; j++){
                System.out.print("   ");
            }

            //stars
            for(int j=0; j<2*n - (2*i+1); j++){
                System.out.print(" * ");
              //  System.out.print(j + "  ");
            }

            //spaces
            for(int j=0; j<i; j++){
                System.out.print("   ");
            }
            System.out.println();
        }
    }
}
