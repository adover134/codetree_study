import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int ans = 0, cnt = 0;
        for (int i = 0; i < 10; i++){
            int a = sc.nextInt();
            if (a >= 0 && a <= 200){
                ans += a;
                cnt += 1;
            }
        }
        System.out.printf("%d %.1f", ans, (float)ans / cnt);
    }
}