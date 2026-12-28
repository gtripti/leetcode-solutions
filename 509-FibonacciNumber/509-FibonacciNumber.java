// Last updated: 12/28/2026, 5:36:29 PM
class Solution {
    public int fib(int n) {
        if(n==0) return 0;
        if(n==1) return 1;
        return fib(n-1) + fib(n-2);
        
    }
}