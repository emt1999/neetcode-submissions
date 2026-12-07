class Solution {
    public String longestCommonPrefix(String[] strs) {
        String firstString = strs[0];
        for(int i = 0; i <firstString.length(); i++){//loop around the characters of the firstString
            for(int j = 1;j<strs.length;j++){//loop through the rest of the strings;
                String secondString = strs[j];
                if(i < secondString.length()){
                    if(firstString.charAt(i) !=secondString.charAt(i)){
                        return firstString.substring(0,i);
                    }
                }else{
                    return firstString.substring(0,secondString.length());
                }   

            }

        }

        return firstString.substring(0, firstString.length());

        
    }
}