import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        String[] names = {"", "John", "Tom", "Paul", "Sam"};
        while (true){
            int a = sc.nextInt();
            if (a > 4) {
                System.out.println("Vacancy");
                break;
            }
            else {
                System.out.println(names[a]);
            }
        }
    }
}