import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int i = 1;
        char c = sc.next().charAt(0);
        while (i <= 8){
            System.out.printf("%c", c);
            i += 1;
        }
    }
}