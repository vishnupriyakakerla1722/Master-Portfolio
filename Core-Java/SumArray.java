class SumArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5,2,3,4,5,6,8,5,5,6,98,4556,53,25,134,35,6,5,3,7,321,1,2,3,4,5,6,7,8,9,};
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        System.out.println("The sum of the array elements is: " + sum);
}
    
}
