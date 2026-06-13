class show{
    int num=888;
    public void getdnum(){
        System.out.println("valiue:"+setnum());
    }

    public int setnum()
    {
        return num;
    }

}



public class sample {
    public static void main(String[] args) {
        show s=new show();
        s.getdnum();
    }
}
