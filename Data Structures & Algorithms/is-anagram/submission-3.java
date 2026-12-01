class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> sMap = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            Character c = s.charAt(i);
            sMap.put(c, sMap.getOrDefault(c, 0) +1);
        }

        HashMap<Character, Integer> tMap = new HashMap<>();

        for(int i = 0; i < t.length(); i++){
            Character c = t.charAt(i);
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        return sMap.equals(tMap);

    }
}
