public class displauseries4 {
    static void main(String[] args) {
        int n = 20, i = 2, j,count=0;
        if (n <=1) {
            System.out.println("enter valid number");
        } else {
            while (i <= n) {
                for (j = 1; j <= n; j++) {
                    if (i % j == 0) {
                        count++;
                    }
                }
            }
        }
    }
}

