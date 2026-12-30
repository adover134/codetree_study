import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String []input = sc.next().split("\\.");
        System.out.printf("%s-%s-%s", input[1], input[2], input[0]);
    }
}