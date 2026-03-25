import java.util.Scanner;

public class Task7 {
    static Scanner sc = new Scanner(System.in);

    static void printReverse(int count) {
        if (count == 0) return;
        int num = sc.nextInt();
        printReverse(count - 1);
        System.out.print(num + " ");
    }

    public static void main(String[] args) {
        int n = sc.nextInt();
        printReverse(n);
    }
}