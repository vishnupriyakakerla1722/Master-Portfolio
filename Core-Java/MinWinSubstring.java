import java.util.Scanner; 

public class MinWinSubstring { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print( "Enter the string: " ); 
        String str = scanner.nextLine(); 
        System.out.print( "Enter the substring: " ); 
        String subStr = scanner.nextLine(); 
        String result = minWindowSubstring(str, subStr); 
        if (result.isEmpty()) { 
            System.out.println( "No valid window found. " ); 
        } else { 
            System.out.println( "Minimum window substring: " + result); 
        } 
    } 

    public static String minWindowSubstring(String str, String subStr) {
        if (str == null || subStr == null || str.length() < subStr.length() || subStr.isEmpty()) {
            return "";
        }

        int[] targetCounts = new int[128];
        int[] windowCounts = new int[128];
        
        for (char c : subStr.toCharArray()) {
            targetCounts[c]++;
        }

        int uniqueTargetChars = 0;
        for (int count : targetCounts) {
            if (count > 0) uniqueTargetChars++;
        }

        int left = 0, right = 0;
        int matchedCharacters = 0;
        int minLength = Integer.MAX_VALUE;
        int minLeft = 0;

        while (right < str.length()) {
            char rightChar = str.charAt(right);
            if (targetCounts[rightChar] > 0) {
                windowCounts[rightChar]++;
                if (windowCounts[rightChar] == targetCounts[rightChar]) {
                    matchedCharacters++;
                }
            }

            while (matchedCharacters == uniqueTargetChars) {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    minLeft = left;
                }

                char leftChar = str.charAt(left);
                if (targetCounts[leftChar] > 0) {
                    if (windowCounts[leftChar] == targetCounts[leftChar]) {
                        matchedCharacters--;
                    }
                    windowCounts[leftChar]--;
                }
                left++;
            }
            right++;
        }

        return minLength == Integer.MAX_VALUE ? "" : str.substring(minLeft, minLeft + minLength);
    }
    scanner.close();
}
