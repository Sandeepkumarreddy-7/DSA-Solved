class Solution {
    public int lengthOfLastWord(String s) {
        int n=s.length();
        int max=0;
        int cnt=0;
        for(int i=0;i<n;i++)
        {   
            if(s.charAt(i)!=' ')
            {
                cnt++;
                max=cnt;
            }
            else
            {
                cnt=0;
            }

            
        }
        return max;
        
    }
}