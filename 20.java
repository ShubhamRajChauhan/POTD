/* 
Leetcode : 20
https://leetcode.com/problems/valid-parentheses/description/
*/


class Solution {
    public boolean isValid(String s) {
        Stack<Character> meow = new Stack<>();

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '[') { //opening
                meow.push(ch);
            } else {
                //closing
                if(meow.isEmpty()) {
                    return false;
                }
                if( (meow.peek() == '(' && ch == ')') //()
                     || (meow.peek() == '{' && ch == '}') //{}
                     || (meow.peek() == '[' && ch == ']')) { //[]
                        meow.pop();
                } else {
                    return false;
                }
            }
        }
        if(meow.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}