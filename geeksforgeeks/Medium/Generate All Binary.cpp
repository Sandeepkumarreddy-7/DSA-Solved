class Solution {
    public ArrayList<String> binstr(int n) {
        ArrayList<String> res=new ArrayList<>();
        bt(n,"",res);
        return res;
    }
    void bt(int n,String s,ArrayList<String> res)
    {
       if(s.length()==n)
       {
           res.add(s);
           return;
       }
       bt(n,s+"0",res);
       bt(n,s+"1",res);
    }
    
}
