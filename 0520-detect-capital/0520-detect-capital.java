class Solution {
    public boolean detectCapitalUse(String word) {
        String word1=word.toUpperCase();
        String word2=word.toLowerCase();
        
        char ch = Character.toUpperCase(word.charAt(0));
        String word3=ch+word2.substring(1);
        if(word.equals(word1)) return true;
        else if(word.equals(word2)) return true;
        else if(word.equals(word3)) return true;
        else return false;
        
    }
}