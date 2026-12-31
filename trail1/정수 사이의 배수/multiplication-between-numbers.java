import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int ans = 0, cnt = 0;
        for (int i = A; i <= B; i++){
            if (i % 5 == 0 || i % 7 == 0){
                ans += i;
                cnt += 1;
            }
        }
        System.out.printf("%d %.1f", ans, (float)ans / cnt);
    }
}