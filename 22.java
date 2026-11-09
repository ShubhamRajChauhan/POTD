/* 
Leetcode : 22
https://leetcode.com/problems/generate-parentheses/description/
*/

//Approach-1: Recursion
//T.C : O(2n* (2^(2n)) -> Removing constant -> O(n * (2^n))
//S.C : O(2*n) -> Removing constant -> O(n) -> recursion stack space - Max depth of recusion tree

/*
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        solve("", n, 0, result);
        return result;
    }

    public void solve(String curr, int n, int length, List<String> result) {
        if(length == 2*n) {
            if(isValid(curr)) {
                result.add(curr);
            }
            return;
        }

        curr += '(';
        solve(curr, n, length+1, result);
        curr = curr.substring(0, curr.length()-1); //remove the last character
        
        curr += ')';
        solve(curr, n, length+1, result);
        curr = curr.substring(0, curr.length()-1); //remove the last character
    }


    private boolean isValid(String str) {
        int sum = 0;
        for(char ch : str.toCharArray()) {
            if(ch == '(') {
                sum++;
            } else {
                sum--;
            }

            if(sum < 0) return false;
        }

        return sum == 0;
    }
}
*/





//Approach-2: Recursion with some smart work
//T.C : O(2^n)
//S.C : O(2*n) -> Removing constant -> O(n) -> recursion stack space - Max depth of recusion tree

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        int open = 0;
        int close = 0;

        solve("", n, 0, result, open, close);
        return result;
    }

    public void solve(String curr, int n, int length, List<String> result, int open, int close) {
        if(length == 2*n) {
            result.add(curr);
            return;
        }

        if(open < n) {
            curr += '(';
            solve(curr, n, length+1, result, open+1, close);
            curr = curr.substring(0, curr.length()-1); //remove the last character
        }
        
        if(close < open) {
            curr += ')';
            solve(curr, n, length+1, result, open, close+1);
            curr = curr.substring(0, curr.length()-1); //remove the last character
        }
    }

}
