/* 
Leetcode : 3360
https://leetcode.com/problems/stone-removal-game/description/
*/


//TC, SC: 0(1)
class Solution {
    public boolean canAliceWin(int n) {
        int take = 10;
        int steps = 0;

        while(n >= take) {
            n -= take;
            take -= 1;
            steps++;
        }

        return steps % 2 == 1; //odd : Alice wins
    }
}




//Maths
//TC, SC: 0(1)
class Solution {
    public boolean canAliceWin(int n) {
        int k = (int) ((21 - Math.sqrt(441 - 8 * n)) / 2);

        return k % 2 == 1; //odd : Alice wins
    }
}
