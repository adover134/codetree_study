import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        boolean found = false;
        for (int i = 0; i < 5; i++){
            int a = sc.nextInt();
            if (a % 3 != 0){
                found = true;
                System.out.println(0);
                break;
            }
        }
        if (found == false){
            System.out.println(1);
        }
    }
}