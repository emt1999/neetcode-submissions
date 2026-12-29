class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> charCounts = new HashSet<>();
        int count = 0;
        int maxCount = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            while(!charCounts.add(s.charAt(right))){
                charCounts.remove(s.charAt(left));
                left++;
                maxCount = Math.max(count,maxCount);
                count = charCounts.size();
            }
            count++;
        }
        return Math.max(count,maxCount);
        
        
    }
}
