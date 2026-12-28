// Last updated: 12/28/2026, 5:37:51 PM
class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int temp = x;
        int rev = 0;
        while(temp > 0){
            rev = rev*10 + temp %10;
            temp = temp / 10;
        }
        if(rev == x) return true;
        else return false;
    }
}