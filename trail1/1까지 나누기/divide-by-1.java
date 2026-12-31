import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int t = N;
        for (int i = 1; i <= N; i++){
            t /= i;
            if (t <= 1) {
                System.out.println(i);
                break;
            }
        }
    }
}