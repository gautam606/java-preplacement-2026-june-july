public class minnum {
    static void main(String[] args) {
        int[] arr = {9, 4, 12, 2, 8};
        int min=arr[0];
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}
