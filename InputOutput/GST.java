import java.util.Scanner;

public class GST {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr product price:");
        int p=sc.nextInt();
        System.out.println("Enter GST percentage : ");
        int gst=sc.nextInt();
        int percentage=(p*gst)/100;
        int finalAmount=p+percentage;
        System.out.println("GST amount :"+percentage);
        System.out.println("Total Amount :"+finalAmount);
    }
}
