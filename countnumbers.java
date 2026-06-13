public class countnumbers {
    static void main(String[] args) {
       var n = 572839;
       int count=0,i;
       while(n>0)
       {
           int r=n%10;
           if(r>5)
           {
               count++;
           }
           n=n/10;
       }
        System.out.println(count);


    }
}
