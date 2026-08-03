import java.util.Scanner;
public class SecondLarg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        System.out.print("Enter the third number: ");
        int num3 = sc.nextInt();

        // int larg = Math.max(Math.max(num1, num2), num3);
        int secondLarg = Math.min(Math.max(num1, num2), Math.max(num1, num3));
        secondLarg = Math.min(secondLarg, Math.max(num2, num3));
        System.out.println("The second largest number is: " + secondLarg);
        sc.close();
    }
}
