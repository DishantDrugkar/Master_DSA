package org.example.STRIVER.maths;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int num = scanner.nextInt();
        int count = 0;
        while(num > 0){
            int lastDigit = num % 10;
            count++;
            num = num / 10;
        }
        System.out.println(count + " Digits");
    }
}
