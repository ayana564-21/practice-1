import java.util.Scanner;

public class Task06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        boolean isEven = n % 2 == 0;
        if (isEven) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }
}
