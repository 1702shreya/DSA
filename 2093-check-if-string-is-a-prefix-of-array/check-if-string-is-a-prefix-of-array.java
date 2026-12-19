class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder b=new StringBuilder();
        for(int i=0;i<words.length;i++)
        {   if(b.length()<s.length() )
            {   if(s.substring(b.length()).startsWith(words[i])){
                    b.append(words[i]);
                    if(b.length() ==s.length())
            {
                return true;
            }
            }
                else{
                return false;
                }
                
            }
         
           
        }
                   return false;

    }
}