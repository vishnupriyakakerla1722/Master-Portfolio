 import java.util.Scanner;
 public class Permutations {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a string to generate its permutations: ");
            String str = sc.nextLine();
            System.out.println("Permutations of the string are:");
            generatePermutations(str, "");
            sc.close();
        }
    
        public static void generatePermutations(String str, String prefix) {
            if (str.length() == 0) {
                System.out.println(prefix);
            } else {
                for (int i = 0; i < str.length(); i++) {
                    String rem = str.substring(0, i) + str.substring(i + 1);
                    generatePermutations(rem, prefix + str.charAt(i));
                }
            }
        }
    
}
