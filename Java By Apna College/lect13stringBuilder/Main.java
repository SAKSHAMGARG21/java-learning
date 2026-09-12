
class Solution {
    public static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        System.out.println(s);
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;        
    }
}   

public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello@34jinmin");
        // sb.append(" World");
        // sb.insert(5, ",");
        // sb.replace(6, 11, "Java");
        // sb.delete(5, 6);
        // sb.reverse();
        System.out.println(Solution.isPalindrome(sb.toString()));
        System.out.println(sb.toString()); // Output: avaJ olleH
    }
}