public class fibonacciseries {
    static void main(String[] args) {
        int n=6;
        int a=0,b=1;
        for(int i=0;i<=n;i++)
        {
            int c=a+b;
            System.out.print(" "+c);
            a=b;
            b=c;
        }
    }
}
