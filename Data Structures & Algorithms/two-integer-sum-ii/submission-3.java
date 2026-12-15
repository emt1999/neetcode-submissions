class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int right = numbers.length-1; //4
        for(int left = 0; left < right ; left++){
            int goal = target-numbers[left]; //2

            if(numbers[right] == goal){
                return new int[]{left+1, right+1};
            }
            if(numbers[right] > goal){
                right--;
                left--;
            }
            
        }
        return new int[]{};
    }
}
