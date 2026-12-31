import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        boolean found = false;
        for (int i = a; i <= b; i++){
            if (i % c == 0){
                found = true;
                System.out.println("NO");
                break;
            }
        }
        if (found == false) System.out.println("YES");
    }
}