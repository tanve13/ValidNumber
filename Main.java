class Solution {
    public boolean isNumber(String s) {
        s = s.trim(); // remove spaces

        boolean numSeen = false;
        boolean dotSeen = false;
        boolean eSeen = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                numSeen = true;
            } 
            else if (c == '.') {
                if (dotSeen || eSeen) return false;
                dotSeen = true;
            } 
            else if (c == 'e' || c == 'E') {
                if (eSeen || !numSeen) return false;
                eSeen = true;
                numSeen = false; // need number after e
            } 
            else if (c == '+' || c == '-') {
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } 
            else {
                return false;
            }
        }

        return numSeen;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        System.out.println(sol.isNumber("2"));          
        System.out.println(sol.isNumber("0089"));      
        System.out.println(sol.isNumber("-0.1"));       
        System.out.println(sol.isNumber("abc"));        
        System.out.println(sol.isNumber("1e"));         
        System.out.println(sol.isNumber("53.5e93"));    
    }
}
