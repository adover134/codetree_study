import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Please write your code here.
        Scanner sc = new Scanner(System.in);
        int Aa = sc.nextInt();
        char As = sc.next().charAt(0);
        int Ba = sc.nextInt();
        char Bs = sc.next().charAt(0);
        if ((Aa >= 19 && As == 'M') || (Ba >= 19 && Bs == 'M')) System.out.println(1);
        else System.out.println(0);
    }
}