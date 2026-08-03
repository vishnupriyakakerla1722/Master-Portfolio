import java.util.Scanner;
class Solutions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = new String(sc.next());
        }
        String doc = sc.next();
        Solutions solution = new Solutions();
        int result = solution.numOfString(arr, doc);
        System.out.println(result);
    }
    public int numOfString(String[] patterns, String word) {
        int count = 0;
        int n = patterns.length;
        for(String pattern : patterns){
            if(word.contains(pattern) == false){
                continue;
            }
            count++;
        }
       return count;
    }
}
