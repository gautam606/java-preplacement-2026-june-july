import java.util.Scanner;

public class primen {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        System.out.println();
        for(int i=0;i<n;i++){
            if(i%2!=0)
            {
                System.out.println(i);
            }
        }

    }
}
