class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> hashKey1 = new HashMap<>();
        HashMap<Character,Integer> hashKey2 = new HashMap<>();
        

        for(Character c : s.toCharArray()){
            hashKey1.put(c, hashKey1.getOrDefault(c, 0) + 1);
        }
        for(Character c : t.toCharArray()){
            hashKey2.put(c, hashKey2.getOrDefault(c, 0) + 1);
        }

        return hashKey1.equals(hashKey2);
        
    }
}
