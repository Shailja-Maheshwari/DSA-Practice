class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
      List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1])  continue;
             int l=nums.length-1;
             int r=i+1;
             while(r<l){
              int s=nums[i]+nums[l]+nums[r];
              if(s==0){
              ans.add(Arrays.asList(
                nums[i],nums[r],nums[l]));
                while(r<l&& nums[l]==nums[l-1]){
                    l--;
                }
                while(r<l&& nums[r]==nums[r+1]){
                    r++;
                }
                l--;
                r++;
              }
              else if(s<0) r++;
              else l--;
              }
             }
             return ans;
        }
    }
