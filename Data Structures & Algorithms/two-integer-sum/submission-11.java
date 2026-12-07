class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(nums[0],0);
        for(int i = 0; i < nums.length; i ++){
            int goal = target - nums[i];
            if(seen.containsKey(goal) && i!=seen.get(goal)){
                return new int[]{seen.get(goal),i};
            }else{
                seen.put(nums[i], i);
            }

        }
        return new int[]{};
    }
}
