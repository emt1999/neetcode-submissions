class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>(); //num, freq
        //update the frequency map
        for(int i : nums){
            freq.put(i, freq.getOrDefault(i, 0)+1);
        }

        ArrayList<Integer>[] buckets = new ArrayList[nums.length];
        //initilize each list
        for(int i = 0; i < nums.length; i++){
            buckets[i] = new ArrayList<>();
        }

        //populate the buckets based on frequency
        for(int i : freq.keySet()){
            int freqVal = freq.get(i) - 1;
            buckets[freqVal].add(i);
        }

        //output the final k values
        int val = 0;
        int[] ans = new int[k];
        for(int i = buckets.length-1; i>=0;i--){
            for(int j : buckets[i]){
                ans[val] = j;
                val+=1;
                if(val == k){
                    return ans;
                }
            }
            
        }
        return ans;

    }
}
