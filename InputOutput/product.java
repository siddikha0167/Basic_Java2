import java.util.Scanner;

public class product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr price of a product : ");
        int p=sc.nextInt();
        System.out.println("Enter quantity of a product : ");
        int qty=sc.nextInt();
        System.out.println("Toatl Price : "+(p*qty));
    }
}
