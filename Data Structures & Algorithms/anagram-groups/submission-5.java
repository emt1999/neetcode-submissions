class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character,Integer>,List<String>> ans = new HashMap<>();

        for (String s : strs){
            Map<Character,Integer> mapKey = new HashMap<>();
            for(Character c : s.toCharArray()){
                mapKey.put(c, mapKey.getOrDefault(c, 0) +1);
            }
            ans.computeIfAbsent(mapKey, k -> new ArrayList<String>());
            ans.get(mapKey).add(s);
        }
        
        return new ArrayList<>(ans.values());
        
    }
}
