import java.util.*;

class StoreEmp {
    String name, dept, date;
    int id;
    double salary;

    StoreEmp(int id, String name, String dept, double salary, String date) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.date = date;
    }

    void display() {
        System.out.println(id + " " + name + " " + dept + " " + salary + " " + date);
    }
}

public class employeecontext {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<StoreEmp> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add  2.Delete  3.Display All  4.Display By ID  5.Exit");
            System.out.print("Enter choice: ");
            int choice  = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();

                System.out.print("Enter name: ");
                String name = sc.next();

                System.out.print("Enter dept: ");
                String dept = sc.next();

                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();

                System.out.print("Enter joining date: ");
                String date = sc.next();

                list.add(new StoreEmp(id, name, dept, salary, date));
                System.out.println("Employee added");
            }

            else if (choice == 2) {
                System.out.print("Enter id to delete: ");
                int id = sc.nextInt();

                boolean found = false;

                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id == id) {
                        list.remove(i);
                        found = true;
                        System.out.println("Employee deleted");
                        break;
                    }
                }

                if (!found)
                    System.out.println("Employee not found");
            }

            else if (choice == 3) {
                for (StoreEmp e : list) {
                    e.display();
                }
            }

            else if (choice == 4) {
                System.out.print("Enter id: ");
                int id = sc.nextInt();

                boolean found = false;

                for (StoreEmp e : list) {
                    if (e.id == id) {
                        e.display();
                        found = true;
                        break;
                    }
                }

                if (!found)
                    System.out.println("Employee not found");
            }

            else if (choice == 5) {
                break;
            }

            else {
                System.out.println("Invalid choice");
            }
        }
    }
}