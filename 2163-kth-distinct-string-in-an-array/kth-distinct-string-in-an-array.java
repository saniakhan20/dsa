class Solution {
    public String kthDistinct(String[] arr, int k) {
        int c=0;
        Map<String,Integer> m=new HashMap<>();
        for(String a:arr)
        m.put(a,m.getOrDefault(a,0)+1);
        for(String a:arr)
        {
            if(m.get(a)==1) c++;
            if(c==k) return a;
        }
        return "";
    }
}