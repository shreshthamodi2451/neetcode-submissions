class Solution 
{
    public int characterReplacement(String s, int k) 
    {
        int res=0;
        HashSet <Character> charSet= new HashSet<>();
        int n= s.length();
        for(char c: s.toCharArray())
        {
            charSet.add(c);
        }
        for(char c: charSet)//charset has all distinct char 
        {
            int count=0;
            int l=0;
            for(int r=0;r<n;r++)// to get the freq of th
            {
                if(s.charAt(r)==c)
                {
                    count++;
                }
                while((r-l+1)-count>k)
                {
                    if(s.charAt(l)==c)
                    {
                        count--;
                    }
                    l++;
                }
                res=Math.max(res, (r-l+1));
            }
        }
        return res;
    }
}
