import java.util.Scanner;

public class Minites {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr minute:");
        int m=sc.nextInt();

        int hour=m/60;
        m=m%60;

        System.out.println("Hour "+hour+" Minites "+m);

    }
}
