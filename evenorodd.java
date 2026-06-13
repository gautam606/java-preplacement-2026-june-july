import java.util.Scanner;

public class evenorodd {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,i,count=0;
        System.out.println("enter the number");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the elements");
        for(i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                count++;
            }
        }
        System.out.println("even number count:"+count);
        System.out.println("odd number count"+(n-count));
    }
}
