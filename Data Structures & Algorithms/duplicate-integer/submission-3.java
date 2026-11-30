class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> exists = new HashSet<>();
        for(Integer i : nums){
            if(exists.add(i) == false){
                return true;
            }
        }
        return false;
    }
}