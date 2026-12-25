class Solution {
    public boolean digitCount(String num) {
    boolean go=go(num);
    return go;
   
    }
    static boolean go(String num){
    char[] arr=num.toCharArray();
    boolean ans=true;
    for(int i=0;i<arr.length;i++){
        int count=0;
        for(int j=0;j<arr.length;j++){
            if(i==arr[j]-'0'){
                count++;
            }
        }
        if(count!=arr[i]-'0'){
           ans=false;
        }
    }
    return ans;
    }

}