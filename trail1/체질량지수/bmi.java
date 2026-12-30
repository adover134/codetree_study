import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt(), w = sc.nextInt();
        float h_percent = (float)h / 100;
        int b = (int)((float)w / (h_percent * h_percent));
        System.out.println(b);
        if (b >= 25){
            System.out.println("Obesity");
        }
    }
}