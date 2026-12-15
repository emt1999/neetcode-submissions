class Solution {
    public boolean isPalindrome(String s) {
        int right = s.length()-1;
       for(int left = 0 ; left < right;left++){
        
        char cL = Character.toLowerCase(s.charAt(left));
        char cR = Character.toLowerCase(s.charAt(right));
        if(!Character.isLetterOrDigit(cL)){
            //if the current char isnt a letter or digit, continue
            continue;
        }
        if(!Character.isLetterOrDigit(cR)){
            right--;
            left--;
            continue;
        }
        if(cL != cR){
            return false;
        }
        right--;

       }
       return true;
    }
}
