import java.util.Scanner;

public class Remainder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr numerator : ");
        int n=sc.nextInt();
        System.out.println("Enter Denominator : ");
        int d=sc.nextInt();
        System.out.println("Remainder : "+(n%d));
    }
}
