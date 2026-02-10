import java.util.Scanner;

public class HelloApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("hi");
        System.out.println("hi");

        sc.close();
    }
}
