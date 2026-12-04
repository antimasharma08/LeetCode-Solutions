class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans=new ArrayList<>();
      for(int i=left ; i<=right ;i++){
        int nums=i;
        boolean valid=true;
        while(nums>0){
            int d=nums%10;
            if(d==0 || i%d!=0){
                valid=false;
                break;
            }
            nums=nums/10;
        }
        if(valid){
            ans.add(i);
        }
      }
        return ans;
      }
      
}