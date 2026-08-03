import java.util.Scanner;
class Kingdom{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        String numberStr = sc.nextLine();
        long totalWeight = 0;
        for(int i = 0; i < numberStr.length(); i++){
            int digit = Character.getNumericValue(numberStr.charAt(i));
            int position = i + 1;
            if(position % 2!= 0){
                totalWeight += ((long)digit * digit) + position;
            }
            else{
                totalWeight += digit + ((long) position * position);
            }
        }
        System.out.println(" The alternating digit weight is: " + totalWeight);
        sc.close();
    }
}

