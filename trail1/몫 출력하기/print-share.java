import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int cnt = 0;
        while (cnt < 3){
            int a = sc.nextInt();
            if (a % 2 == 1) continue;
            System.out.println(a / 2);
            cnt += 1;
        }
    }
}