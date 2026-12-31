import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        for (int i = B; i >= A; i--){
            System.out.printf("%d ", i);
        }
    }
}