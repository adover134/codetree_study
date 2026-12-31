import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        for (int i = A; i <= B; i += 2)
            System.out.printf("%d ", i);
    }
}