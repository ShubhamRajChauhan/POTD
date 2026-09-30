/* 
Leetcode : 1111
https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/description/
*/


//TC: 0(n)
class Solution {
    public int[] maxDepthAfterSplit(String seq) {
        int depth = 0;
        int[] result = new int[seq.length()];

        for(int i=0; i<seq.length(); i++) {
            char ch = seq.charAt(i);
            if(ch == '(') {
                depth++;
                result[i] = (depth%2==0) ? 0: 1;
            } else { // ')'
                result[i] = (depth%2==0) ? 0: 1;
                depth--;
            }
        }
        return result;
    }
}