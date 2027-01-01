package Beginner_Problems.Patterns.Pattern07;

import java.util.Scanner;

public class Pattern_07 {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int input = Integer.parseInt(sc.nextLine().trim());

    for(int row=1;row<=input;row++){
        for(int space=1;space<=input - row;space++){
            System.out.print(" ");
        }
        for(int stars=1;stars<=2*row-1;stars++){
            System.out.print("*");
        }
        System.out.println();
    }
    }
}
