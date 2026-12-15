class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int right = nums.length - 1;
            int left = i + 1;
            int target = -nums[i];
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }
            while (left < right) {
                if (nums[right] + nums[left] == target) {
                    ans.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left -1]) {
                        left++;
                    }
                } else if (nums[left] + nums[right] < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return ans;
    }
}
