import java.util.Scanner;

public class persentageS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr 5 subject marks:");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        int m4=sc.nextInt();
        int m5=sc.nextInt();
        int total=m1+m2+m3+m4+m5;
        double p=(total/500.0)*100;
        System.out.println("Total:"+total);
        System.out.println("Percentage :"+p);
    }
}
