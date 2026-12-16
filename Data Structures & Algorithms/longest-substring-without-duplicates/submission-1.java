class Solution 
{
    public int lengthOfLongestSubstring(String s) 
    {
        HashSet <Character> charSet= new HashSet<>();
        int l=0;
        int n= s.length();
        int res=0;
        for(int r=0; r<n;r++)
        {
            //check if r is not in set already
            while(charSet.contains(s.charAt(r)))
            {
                charSet.remove(s.charAt(l));
                l++;
            }
            charSet.add(s.charAt(r));
            res= Math.max(res, r-l+1);
        }
        return res;
    }
}
