import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        boolean found = false;
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        for (int i = a; i <= b; i++){
            if (i % c == 0){
                System.out.println("YES");
                found = true;
                break;
            }
        }
        if (found == false) System.out.println("NO");
    }
}