class SumDigits {
    public static void main(String[] args) {
        int number = 354575;
        int sum = 0;

        while (number != 0) {
            sum += number % 10;
            number /= 10;
        }

        System.out.println("The sum of the digits in the number is: " + sum);
    }
}
