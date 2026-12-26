package Beginner_Problems.Patterns.Pattern03;

import java.util.Scanner;

public class Pattern_03 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int input = Integer.parseInt(sc.nextLine().trim());

        for(int row=1;row<=input;row++){
            for(int col=1;col<=row;col++){
                System.out.print(col);
            }
            System.out.println();
        }

    }

}
