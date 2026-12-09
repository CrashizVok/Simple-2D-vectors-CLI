import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("A = ");
        String A = scanner.nextLine();
        SimpleVector2D a = new SimpleVector2D(A);
        System.out.print("B = ");
        String B = scanner.nextLine();
        SimpleVector2D b = new SimpleVector2D(B);
        SimpleVector2D sum = (SimpleVector2D) a.add(b);
        System.out.printf("A + B = %s%n", sum);
    }
}