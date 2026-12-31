import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int ans = 0, N = sc.nextInt();
        for (int i = 1; i <= N; i++){
            if (i % 4 == 0){
                if (i % 100 == 0 && i % 400 != 0) continue;
                else ans += 1;
            }
        }
        System.out.println(ans);
    }
}