public class greatnum10 {
    static void main(String[] args) {
        int[] arr = {4, 12, 7, 18, 3, 25};
        int count=0;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>10)
            {
                count++;
            }
        }
        System.out.println(count);
    }
}
