class SquarePattern {
    public static void main(String[] args) {
        int n = 5; // Example size of the square pattern
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
