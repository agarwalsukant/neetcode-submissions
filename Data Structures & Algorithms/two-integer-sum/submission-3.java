class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> map = new HashMap<>();
        int[] out = new int[2];

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<nums.length;i++){
            int cmp = target - nums[i];
            if(map.containsKey(cmp) && map.get(cmp)!=i){
                if(i <= map.get(cmp)){
                    out[0] = i;
                    out[1] = map.get(cmp);
                }else{
                      out[1] = i;
                    out[0] = map.get(cmp);
                }
                return out;
            }
        }

        return null;
    }
}
