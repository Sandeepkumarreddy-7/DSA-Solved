class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> res=new ArrayList<>();

        pare(n,0,0,"",res);return res;

    }
    void pare(int n,int open,int close,String s,ArrayList<String> res)
    {
        if(s.length()==2*n)
        
        {
            res.add(s);
            return;
        }

        if(open<n)
        {
            pare(n,open+1,close,s+"(",res);
            
        }
        if(close<open)

        {
            
              pare(n,open,close+1,s+")",res);

        }

    }
}