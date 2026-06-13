
    class alpha{
        int num=234;

        final void display()
        {
            System.out.println(" "+num);
        }
    }
    class beta extends alpha{
        public void displaya()
        {
            super.display();
        }
    }
    public class oops {
        static void main(String[] args) {
            beta b=new beta();
            b.displaya();
        }
}
