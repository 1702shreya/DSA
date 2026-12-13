class Solution {
    public String replaceDigits(String s) {
        StringBuilder b =new StringBuilder();
        for(int i=0;i<s.length();i++)
        {   
            int a=(int)s.charAt(i);
            if(a>=48 && a<=57)
            {
                char m=(char)(s.charAt(i-1)+(s.charAt(i)-'0'));
                b.append(m);
            }
            else
             b.append(s.charAt(i));
        }
        return b.toString();
    }
}