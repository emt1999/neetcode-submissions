class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> charCounts = new HashSet<>();
        int count = 0;
        int maxCount = 0;
        int left = 0;
        int right = 0;
        for(int i = 0; i < s.length(); i++){
            while(!charCounts.add(s.charAt(right))){
                charCounts.remove(s.charAt(left));
                left++;
                maxCount = Math.max(count,maxCount);
                count = charCounts.size();
            }
            count++;
            right++;
        }
        return Math.max(count,maxCount);
        
        
    }
}
