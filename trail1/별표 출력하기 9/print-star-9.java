import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for(int i = 1; i <= N; i++){
            for (int j = 1; j <= (N - i); j++){
                System.out.printf("  ");
            }
            for (int j = 1; j <= (i * 2 - 1); j++){
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}