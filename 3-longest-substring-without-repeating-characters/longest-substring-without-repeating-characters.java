class Solution {
    public int lengthOfLongestSubstring(String s) {
    int n=s.length();
    int maxlen=0;
      int left=0;
      int [] freq=new int[256];
      for(int right=0;right<n;right++)
      {
        char ch=s.charAt(right);
        freq[ch]++;
        while(freq[ch]>1)
        {
            freq[s.charAt(left)]--;
            left++;
        }
        int len=right-left+1;
         maxlen=Math.max(len,maxlen);
      }
      return maxlen;
}
}
/*class Solution {
    public int lengthOfLongestSubstring(String s) {
    int n=s.length();
    int maxlen=0;
      int left=0;
      int [] freq=new int[256];
      for(int right=0;right<n;right++)
      {
        char ch=s.charAt(right);
        freq[ch]++;
        if(freq[ch]>1)
        {
            freq[s.charAt(left)]--;
            left++;
        }
        int len=right-left+1;
         maxlen=Math.max(len,maxlen);
      }
      return maxlen;
}
}
*/