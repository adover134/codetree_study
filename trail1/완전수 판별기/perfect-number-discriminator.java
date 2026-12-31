import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i < N; i++){
            if (N % i == 0) sum += i;
        }
        if (sum == N){
            System.out.println('P');
        }
        else{
            System.out.println('N');
        }
    }
}