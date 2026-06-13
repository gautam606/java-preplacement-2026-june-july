public class maximin {
    static void main(String[] args) {
        int[] arr = {4, 9, 2, 15, 6};
        int max=0,min=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
