import java.util.Scanner;

public class hackerrank3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1="java",s2,s3;
        s1=sc.nextLine();
        s2=sc.nextLine();
        s3=sc.nextLine();
        System.out.println("enter value");
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int n3=sc.nextInt();
        System.out.println("==================================");
        System.out.printf("%-15s%03d\n",s1,n1);
        System.out.printf("%-15s%03d\n",s2,n2);
        System.out.printf("%-15s%03d\n",s3,n3);
    }
}
