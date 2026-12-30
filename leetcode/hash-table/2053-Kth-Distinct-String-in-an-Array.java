class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        // HashSet<String> set=new HashSet<>();
        // int idx=0;
        // int cnt=0;
        
        // for(String num:arr)
        // {
        //     if(set.contains(num))
        //     {
        //         set.remove(num);
        //     }
        //     else
        //     {
        //     set.add(num);
        //     }

        // }
        //     for(String c:set)
        //     {
        //         cnt=0;
        //         for(int i=0;i<n;i++)
        //     {

        //         if(arr[i].equals(c))
        //         {
        //             if(cnt<1)
        //             {
        //             idx=i;
        //             cnt++;
        //             }
        //             else
        //             {
        //             return arr[i];
        //             }

        //         }
        //     }
        // }
        
        // if(cnt==1)
        // {
        //     return arr[idx];
        // }
        // return "";
        HashMap<String,Integer> map=new HashMap();
        for(String num:arr)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(String s:arr)
        {
            if(map.get(s)==1)
            {
                k--;
            }
            if(k==0){
                return s;

            }
        }
        return "";
    

       
        
    }
}