class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0 ;
        int length = words.length ;
        String word = "" ;
        while ( word.length() <= s.length() && i < length ){
            word += words[i] ;
            if ( word.equals(s) ){
                return true ;
            }
            i++ ;
        }
        return false ;
    }
}