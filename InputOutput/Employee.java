import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr Basic salary,HRA,DA :");
        int bs=sc.nextInt();
        int hra=sc.nextInt();
        int da=sc.nextInt();
        System.out.println("Gross Salary : "+(bs+hra+da));
    }
    
}
