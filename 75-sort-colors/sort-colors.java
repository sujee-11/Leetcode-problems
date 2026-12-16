class Solution {
    public void sortColors(int[] nums) {
        int zc=0,oc=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)++zc;
            if(nums[i]==1)++oc;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(i<zc)nums[i]=0;
            if(i >= zc && i < zc+oc)nums[i]=1;
            if(i>=zc+oc&&i<nums.length)nums[i]=2;
        }
    }
}