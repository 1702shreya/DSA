class Solution {
    public String[] divideString(String s, int k, char fill) {
       int m=(int)Math.ceil((double)s.length()/k);
       
        String[] a=new String[m];
        int i=0;
        int c=0;
        String st="";
        int n=0;
        while(i<s.length())
        {

            if(c<k)
            {
               st=st+s.charAt(i);
               c++;
               i++;
            }
            else
            {
                c=0;
                a[n]=st;
                n++;
                st="";
            }

        }
       
        while(c<k)
        {
            st=st+fill;
            c++;
        }
          a[n]=st;
       
        return a;
    }
}