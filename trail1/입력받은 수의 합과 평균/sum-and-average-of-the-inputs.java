import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int ans = 0;
        for (int i = 0; i < N; i++){
            ans += sc.nextInt();
        }
        System.out.printf("%d %.1f", ans, (float)ans / N);
    }
}