class Solution {
    public long coloredCells(int n) {
        long re=go(n);
        return re;
    }
    static long go(int n){
       return 2L*n*(n-1)+1; 
    }
}