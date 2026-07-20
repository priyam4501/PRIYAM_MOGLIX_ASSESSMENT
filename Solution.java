/*
    Given a string containing just the characters '(' and ')', return the 
    length of the longest valid (well-formed) parentheses substring. 
    
    Example 1: Input: s = "(()" 
    Output: 2 
    Explanation: The longest valid parentheses substring is "()". 
    
    Example 2: Input: s = ")()())" 
    Output: 4 
    Explanation: The longest valid parentheses substring is "()()". 
    
    Example 3:Input: s = "" 
    Output: 0 
    
    Constraints: 
        0 <= s.length <= 3 * 104 
        s[i] is '(', or ')'.
 */

public class Solution {
    public static int longestValidParentheses(String s){
        int n = s.length();

        if(n == 0)
            return 0;

        int [] stack = new int[n+1];
        int top = 0;

        stack[top] = -1;

        int maxLen = 0;

        for(int i = 0; i < n; i++){
            char c = s.charAt(i);

            if(c == '('){
                top++;
                stack[top] = i;
            }else{
                top--;

                if(top < 0){
                    top++;
                    stack[top] = i;
                }else{
                    int len = i - stack[top];
                    maxLen = (len > maxLen) ? len : maxLen;
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String s1 = "(()";
        String s2 = ")()())";
        String s3 = "";

        System.out.println("Input : " + s1 + " Output : " + longestValidParentheses(s1));
        System.out.println("Input : " + s2 + " Output : " + longestValidParentheses(s2));
        System.out.println("Input : " + s3 + " Output : " + longestValidParentheses(s3));
    }
}