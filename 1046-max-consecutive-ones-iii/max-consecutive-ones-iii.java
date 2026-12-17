/*class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;;
        int maxlen=0;
        for(int i=0;i<n;i++)
        {
            int zeros=0;
            for(int j=i;j<n;j++)
            {
                if(nums[j]==0)
                {
                    zeros++;
                }
                if(zeros<=k)
                {
                    maxlen=Math.max(maxlen,j-i+1);
                }
                else
                {
                    break;
                }
            }

        }
        return maxlen;
    }
}
*/

class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int right=0;
        int maxlen=0;
        int zeros=0;
        int n=nums.length;
        while(right<n)
        {
            if(nums[right]==0)
            {
                zeros++;
            }
            if(zeros>k)
            {
                if(nums[left]==0)
                {
                    zeros--;
                }
                left++;
            }
            int len=right-left+1;
            maxlen=Math.max(len,maxlen);
            right++;
        }
        return maxlen;
    }
}