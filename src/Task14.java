import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Math.abs(scanner.nextInt());
        int count = 0;
        if (n == 0) {
            count = 1;
        }
        while (n > 0) {
            n = n / 10;
            count++;
        }
        System.out.println(count);
    }
}
