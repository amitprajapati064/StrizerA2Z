package Beginner_Problems.Patterns.Pattern06;

import java.util.Scanner;

public class Pattern_06 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int input = Integer.parseInt(sc.nextLine().trim());

        for(int row=1;row<=input;row++) {
            for (int col = 1; col <= input - row + 1; col++) {
                System.out.print(col);
            }
            System.out.println();
        }
    }
}
