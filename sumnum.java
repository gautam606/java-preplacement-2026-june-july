public class sumnum {
   public static void main(String[] args) {
        int n = 12345;
        int sum=0,i;
        while(n>0)
        {
            int r=n%10;
            sum+=r;
            n=n/10;
        }
       System.out.println(sum);
    }
}
