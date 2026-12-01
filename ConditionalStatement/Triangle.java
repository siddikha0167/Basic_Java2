package ConditionalStatement;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 sides of triangle :");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a==b && b==c){
            System.out.println("Eqilateral...");
        }else if((a==b && c!=b)||(b==c && a!=b)||(a==c && b!=a )){
            System.out.println("Isosceles...");
        }else{
            System.out.println("Scalene.....");
        }
    }
}
