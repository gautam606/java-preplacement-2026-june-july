public class stringreverse {
    public static void main(String[] args) {
        String s="hello world";
        String w=s.toLowerCase().replace(" ","");
//        String rev=new StringBuilder(words).reverse().toString();
//        System.out.println(rev);
        char[]str=w.toCharArray();
        int left=0,right=w.length()-1;
        while(left<right)
        {
            char temp=str[left];
            str[left]=str[right];
            str[right]=temp;
            left++;
            right--;
        }
        for(int i=0;i< str.length;i++)
        {
            System.out.print(str[i]);
        }
    }
}
