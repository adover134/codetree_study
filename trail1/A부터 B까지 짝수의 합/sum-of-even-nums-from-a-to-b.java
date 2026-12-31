import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        if (A % 2 == 1) A += 1;
        if (B % 2 == 1) B -= 1;
        int ans = 0;
        for (int i = A; i <= B; i += 2){
            ans += i;
        }
        System.out.println(ans);
    }
}