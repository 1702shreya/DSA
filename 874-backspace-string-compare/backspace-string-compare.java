class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i=s.length()-1;
        String s1="";
        int c=0;
        while(i>=0)
        {   
            if(s.charAt(i)=='#')
            {
                c++;
            }
            else if(c>0)
            {
                c--;
                
            }
            else
            {
                    s1=s1+s.charAt(i);
                   
            }
            i--;
        }

         int j=t.length()-1;
        String s2="";
        int c1=0;
        while(j>=0)
        {   
            if(t.charAt(j)=='#')
            {
                c1++;
            }
            else if(c1>0)
            {
                c1--;
                
            }
            else
            {
                    s2=s2+t.charAt(j);
                   
            }
            j--;
        }
        return s1.equals(s2);
    }
}