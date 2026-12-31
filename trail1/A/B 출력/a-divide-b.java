import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        String ans = "", below = "";
        if (A > B){
            ans += (A / B);
            A %= B;
        }
        below += ".";
        A *= 10;
        while (A < B){
            A *= 10;
            below += 0;
        }
        for (int i = 0; i < 20; i++){
            while (A < B) {
                A *= 10;
                below += 0;
            }
            below += A / B;
            A = (A % B) * 10;
            if (A == 0) break;
        }
        int b = below.length();
        for (; b < 21; b ++){
            below += 0;
        }
        if (below.length() > 21){
            below = below.substring(0, 21);
        }
        if (ans.equals("")){
            ans = "0" + ans;
        }
        System.out.println(ans + below);
    }
}