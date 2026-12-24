package Beginner_Problems.Patterns.Pattern01;
import java.util.*;
public class Pattern_01 {

    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        int  input = Integer.parseInt(sc.nextLine().trim());

        for(int row =1;row <=input;row++){
            for(int col=1;col<=input;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
