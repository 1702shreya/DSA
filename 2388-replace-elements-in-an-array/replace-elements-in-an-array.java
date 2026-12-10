class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
   
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++)
        {
            int old =operations[i][0];
            int n =operations[i][1];
            int id=map.get(old);
            nums[id]=n;

            map.remove(old);
            map.put(n,id);
        }
        return nums;
    }
}