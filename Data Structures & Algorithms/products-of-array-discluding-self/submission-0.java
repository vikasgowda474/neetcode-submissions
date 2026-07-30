class Solution {
    public int[] productExceptSelf(int[] nums) {
      int maxprod=1;
      int zero=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]==0){
            zero++;
        }else{
        maxprod=maxprod*nums[i];
      }
    }  
      int[]ans=new int[nums.length];
      for(int i=0;i<nums.length;i++){
        if(zero>1){
            ans[i]=0;
        }else if(zero==1){
            if(nums[i]==0){
                ans[i]=maxprod;
            }else{
                ans[i]=0;
            }
        }else{
        ans[i]=maxprod/nums[i];
        }
      }
      return ans;
    }
}  
