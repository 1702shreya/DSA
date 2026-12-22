class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character,Integer> h=new HashMap<>();
       for(int i=0;i<s.length();i++)
       {
        char a=s.charAt(i);
        h.put(a,h.getOrDefault(a,0)+1);
       } 
       List<Integer> c=new ArrayList<>(h.values());
       Collections.sort(c);
       int d=c.size()-k;
       if(d<=0)
       {
        return 0;
       }
       int deletion=0;
       for(int i=0;i<d;i++)
       {
        deletion+=c.get(i);
       }
       return deletion;
    }
}