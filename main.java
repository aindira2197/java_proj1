import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Son kiriting: ");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Juft son");
        } else {
            System.out.println("Toq son");
        }

    }
}
