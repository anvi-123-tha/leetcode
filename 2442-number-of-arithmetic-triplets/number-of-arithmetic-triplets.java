class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int re=go(nums,diff);
        return re;
    }
    static int go(int[] nums,int diff){
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                for(int k=j+1;k<nums.length;k++){
                    if((i<j) && (j<k) && ((nums[j]-nums[i])==diff) && ((nums[k]-nums[j])==diff)){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}