import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), a = 0, b = 0, c = 0;
        for (int i = 1; i <= n; i++){
            if (i % 12 == 0) c += 1;
            else if (i % 3 == 0) b += 1;
            else if (i % 2 == 0) a += 1;
        }
        System.out.printf("%d %d %d", a, b, c);
    }
}