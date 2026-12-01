import java.util.Scanner;

class TotalBill{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter amount : ");
        int amount=sc.nextInt();
        System.out.println("Enter Discount percentage :");
        double discount=sc.nextDouble();
        double total=amount-discount;
        System.out.println("Total Bill : "+total);
    }
}