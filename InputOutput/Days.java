import java.util.Scanner;

public class Days {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr a no.of days:");
        int d=sc.nextInt();

        int year=d/365;
        d=d%365;

        int weeks=d/7;
        int remainingdays=d%7;

        System.out.println("weeks :"+weeks);
        System.out.println("year :"+year);
        System.out.println("remainning days : "+remainingdays);
    }
}
