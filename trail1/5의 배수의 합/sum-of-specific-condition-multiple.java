import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int ans = 0;
        if (A < B){
            for (int i = A; i <= B; i++){
                if (i % 5 == 0) ans += i;
            }
        }
        else {
            for (int i = B; i <= A; i++){
                if (i % 5 == 0) ans += i;
            }
        }
        System.out.println(ans);
    }
}