class Solution {
    public int firstMatchingIndex(String s) {
       int re=go(s);
       return re;
    }
    static int go(String s){
        char[] str=s.toCharArray();
        int n=str.length;
        for(int i=0;i<n;i++){
            if(str[i]==str[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}