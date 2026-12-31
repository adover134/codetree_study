import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(), B = sc.nextInt();
        int sum = 0;
        if (A % 6 != 0)
            A += (6 - (A % 6));
        for (int i = A; i <= B; i += 6){
            if (i % 8 != 0){
                sum += i;
            }
        }
        System.out.println(sum);
    }
}