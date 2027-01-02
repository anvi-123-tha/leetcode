class Solution {
    public int secondHighest(String s) {
       char[] arr=s.toCharArray();
       int max=-1;
       for(int i=0;i<arr.length;i++){
        if(Character.isDigit(arr[i])){
            int digit=arr[i]-'0';
            if(digit>max){
                max=digit;
            }
        }
       }
       int sec=-1;
       for(int i=0;i<arr.length;i++){
        if(Character.isDigit(arr[i])){
            int digit=arr[i]-'0';
            if(digit<max && digit>sec){
                sec=digit;
            }
        }
       }
       return sec;
 }
}