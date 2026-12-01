package ConditionalStatement;

import java.util.Scanner;

public class Electricity {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter units :");
        int a=sc.nextInt();
        if(a<=100){
            System.out.println("Charge : "+(a*2));
        }else if(a>=100 && a<=200){
            System.out.println("Charge : "+(a*3));
        }else{
            System.out.println("Charge : "+(a*5));
        }
    }    
}
