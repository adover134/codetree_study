import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        for (int i = 1; i <= N; i++){
            if (i % 3 == 0) System.out.printf("0 ");
            else{
                int t = i, c = 0;
                boolean found = false;
                while (t > 0){
                    c = t % 10;
                    if (c > 0 && c % 3 == 0) {
                        found = true;
                        break;
                    }
                    t /= 10;
                }
                if (found == true){
                    System.out.printf("0 ");
                }
                else System.out.printf("%d ", i);
            }
        }
    }
}