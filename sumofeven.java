public class sumofeven {
    static void main(String[] args) {
        int sum=0;
        int[] arr = {2, 5, 8, 11, 14};
        int nums[]=new int[arr.length];
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                nums[i]=arr[i];
            }
        }
        for(int i=0;i< nums.length;i++)
        {
            sum+=nums[i];
        }

        System.out.println(sum);
    }
}
