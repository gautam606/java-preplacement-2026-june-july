class stud{
    int regno;
    private String name;
    double percent;


    stud(int regno,double percent)
    {
        this.regno=regno;
        this.percent=percent;
    }

    void display(){
        System.out.println("register no:"+regno);
        System.out.println("register no:"+percent);
    }
}



public class sample1 {
    static void main(String[] args) {
        stud s=new stud(101,78.25);

    }
}
