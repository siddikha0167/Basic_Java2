package ConditionalStatement;

import java.util.Scanner;

public class Driving {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age :");
        int a=sc.nextInt();
        if(a>18){
            System.out.println("Eligible for Driving License..");
        }else{
            System.out.println("NOT Eligible for Driving License..");
        }
    }
}
