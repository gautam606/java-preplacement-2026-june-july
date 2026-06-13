import java.util.Scanner;

class student{
    int regno;
    String name;
    double cgpa;

    void inputst()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the regno");
        regno= sc.nextInt();
        System.out.println("\nenter the name");
        name=sc.next();
        System.out.println("\nenter the cgpa");
        cgpa=sc.nextDouble();
    }

    void displayst()
    {
        System.out.println("regno:"+regno);
        System.out.println("\tname:"+name);
        System.out.println("\tcgpa:"+cgpa);
    }
}


public class oops2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of students");
        int n = sc.nextInt();
        student st[] = new student[n];
        System.out.println("inserting value");
        for (int i = 0; i < n; i++) {
            st[i] = new student();
            st[i].inputst();
        }
        System.out.println("displaying value");
        for (int i = 0; i < n; i++) {
            st[i].displayst();
        }
    }
}

