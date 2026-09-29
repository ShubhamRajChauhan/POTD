/* 
Leetcode : 1614
https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/description/
*/


//Approach 1: TC, SC: 0(n)
public class Solution {
    public int maxDepth(String s) {
        int result = 0;
        Stack<Character> st = new Stack<>();
        
        for(char ch : s.toCharArray()) {
            if(ch == '(') {
                st.push(ch);
            } else if (ch == ')') {
                st.pop();
            }
            
            result = Math.max(result, st.size());
        }
        
        return result;
    }
}





//Approach 2: TC: 0(n), SC: 0(1)
public class Solution {
    public int maxDepth(String s) {
        int result = 0;
        int brackets = 0;

        for(char ch : s.toCharArray()) {
            if(ch == '(') {
                brackets++;
            } else if (ch == ')') {
                brackets--;
            }
            
            result = Math.max(result, brackets);
        }
        
        return result;
    }
}