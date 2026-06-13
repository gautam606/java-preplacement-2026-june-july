public class posnegzer {
    static void main(String[] args) {
        int[] arr = {5, -2, 0, 8, -7, 3};
        int poscount=0, negcount=0,zer=0;
        for(int i=0;i< arr.length;i++)
        {
            if(arr[i]>0)
            {
                poscount++;
            }
            else if(arr[i]<0)
            {
                negcount++;
            }
            else {
                zer++;
            }
        }

        System.out.println(poscount);
        System.out.println(negcount);
        System.out.println(zer);
    }
}
