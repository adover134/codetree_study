import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), a;
        for (int i = 0; i < N; i++){
            a = sc.nextInt();
            if (a % 2 == 1 && a % 3 == 0){
                System.out.println(a);
            }
        }
    }
}