import java.util.Scanner;

public class PerimeterSqare {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter side value :");
        int s=sc.nextInt();
        int perimeter=4*s;
        System.out.println("Perimeter of square :"+perimeter);
    }
}
