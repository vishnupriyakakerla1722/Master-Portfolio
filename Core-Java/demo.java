public class demo {
    public static void main(String[] args) {
        int number = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();
        }
    }
}