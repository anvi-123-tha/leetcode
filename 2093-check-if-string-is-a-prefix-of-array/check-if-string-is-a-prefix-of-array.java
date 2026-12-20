class Solution {
    public boolean isPrefixString(String s, String[] wrds){
    String st="";
    for(int i=0;i<wrds.length;i++){
        st=st+wrds[i];
    if(st.length()>s.length()){
    return false;
 }   
 if(st.equals(s)){
    return true;
 }   
 }
 
 return false;
}
}