public class primenumber {
    static void main(String[] args) {
        int n=9,count=0,i=2;
        int arr[]=new int[9];
        for(i=2;i<=n;i++)
        {
            for(int j=2;j<=n;j++)
            {
                if(i%j==0)
                {
                    count++;
                }
            }
        }
        System.out.println(count);
//        for (int k=0;k< args.length;k++)
//        {
//            System.out.println(arr[k]);
//        }


    }
}
