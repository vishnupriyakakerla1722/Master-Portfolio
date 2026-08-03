class SmallestArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 8, 30, 15};
        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        System.out.println("The smallest element in the array is: " + smallest);
    }
}