import java.util.Scanner;
public class Main {
    public static int five_sum(int A, int B){
        int ans = 0;
        for (int i = A; i <= B; i++){
            if (i % 5 == 0) ans += i;
        }
        return ans;
    }
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int ans = 0;
        if (A < B){
            ans = five_sum(A, B);
        }
        else {
            ans = five_sum(B, A);
        }
        System.out.println(ans);
    }
}