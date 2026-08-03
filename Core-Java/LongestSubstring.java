import java.util.Scanner;

public class LongestSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        System.out.println("Longest substring without repeating characters: " + longestSubstring(str));
    }

    public static String longestSubstring(String s) {
        if (s == null || s.length() == 0) return "";

        int start = 0, maxLength = 0;
        java.util.Map<Character, Integer> charIndexMap = new java.util.HashMap<>();

        for (int end = 0; end < s.length(); end++) {
            char currentChar = s.charAt(end);
            if (charIndexMap.containsKey(currentChar)) {
                start = Math.max(start, charIndexMap.get(currentChar) + 1);
            }
            charIndexMap.put(currentChar, end);
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return s.substring(start, start + maxLength);
        scanner.close();
    }
}