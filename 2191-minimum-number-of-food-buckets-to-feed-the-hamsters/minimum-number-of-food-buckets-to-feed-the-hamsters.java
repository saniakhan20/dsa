class Solution {
    public int minimumBuckets(String hamsters) {
        int n=0;
        char[] s=hamsters.toCharArray();
        for(int i=0;i<s.length;i++)
        {
            if(s[i]=='H')
            {
                if(i>0 && s[i-1]=='B') continue;
                if(i+1<s.length && s[i+1]=='.') { s[i+1]='B'; n++;}
                else if(i>0 && s[i-1]=='.') { s[i-1]='B'; n++; }
                else return -1;
            }
        }
        return n;
    }
}


/*i>0 already b continue
i+1<s.length s[i+1]=b n++
i>0 s[i-1]=b n++
else return -1;
return n*/