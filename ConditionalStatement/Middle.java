package ConditionalStatement;

import java.util.Scanner;

public class Middle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 numbers :");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if((a>b && a<c) || (a<b && a>c)){
            System.out.println("Middle number :"+a);
        }else if((b>a && b<c) || (b<a && b>c)){
            System.out.println("Middle number :"+b);
        }else{
            System.out.println("Middle number :"+c);
        }
    }    
}
