class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int maxi=0;
        for(int i=0;i<n;i++)
        {
            int[] freq=new int[256];
            Arrays.fill(freq,0);
        for(int j=i;j<n;j++)
        {
            char ch=s.charAt(j);
            if(freq[ch]==1)
            {
                break;
            }
            int len=j-i+1;
            maxi=Math.max(maxi,len);
            freq[ch]++;
        }
    }
    return maxi;
}
}