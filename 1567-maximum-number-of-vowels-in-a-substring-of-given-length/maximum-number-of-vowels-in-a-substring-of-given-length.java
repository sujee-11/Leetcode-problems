class Solution {
    public int maxVowels(String s, int k) {
        int cnt=0;
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);
            if(isVowel(ch))
            {
                cnt++;
            }
        }
        int maxi=cnt;
        for(int i=k;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(isVowel(ch))
            {
                cnt++;
            }
            if(isVowel(s.charAt(i-k)))
            {
                cnt--;
            }
            maxi=Math.max(maxi,cnt);
        }
        return maxi;
    }
    private boolean isVowel(char ch)
    {
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u';
    }
}