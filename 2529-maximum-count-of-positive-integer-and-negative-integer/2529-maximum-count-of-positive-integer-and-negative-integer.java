class Solution {
    public int maximumCount(int[] nums) {
        int ecount=0;
        int ocount=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                ecount++;
            }else if(nums[i]<0){
                ocount++;
            }
        }
        if(ecount>ocount){
            return ecount;
        }
        return ocount;
    }
}