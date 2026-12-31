import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a, ans = 0;
        for (int i = 0; i < 10; i++){
            a = sc.nextInt();
            if (a % 2 == 1) ans += 1;
        }
        System.out.println(ans);
    }
}