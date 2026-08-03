class MinArray {
    public static void main(String[] args) {
        int[] arr = {100, 200, 17, 58, 30, 115};
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("The minimum element in the array is: " + min);
    }
}