class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numsSeen = new HashMap<>(); //number, index

        for(int i = 0; i < nums.length; i++){
            int goal = target - nums[i];
            if(numsSeen.containsKey(goal)){
                return new int[]{numsSeen.get(goal), i};
            }
            numsSeen.put(nums[i],i);

        }
          return new int[]{};
    }
}
