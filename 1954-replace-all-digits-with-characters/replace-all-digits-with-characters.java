class Solution {
    public String replaceDigits(String s) {
    char[] str=s.toCharArray();
    for(int i=1;i<str.length;i=i+2){
        if(i%2!=0){
           str[i]=shift(str[i-1],str[i]-'0');
        }
    }
    return new String(str);
    }
   char shift(char c,int x){
    char ans=(char)(c+x);
    return ans;
   }
    
}