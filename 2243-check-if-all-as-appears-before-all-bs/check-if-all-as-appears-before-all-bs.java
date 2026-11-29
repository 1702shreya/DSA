class Solution {
    public boolean checkString(String s) {
        int i=0;
        while(s.charAt(i)=='a'&& i<s.length())
        {
            i++;
             if(i==s.length())
         return true;
        }
         while(s.charAt(i)=='b' && i<s.length())
        {
            i++;
            if(i==s.length())
         return true;
        }
        
       return false;
    }
}