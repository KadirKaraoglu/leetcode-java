class Solution {
    public String mergeAlternately(String word1, String word2) {
        int min;
        String s = "";
        if(word1.length() < word2.length()){
            min = word1.length();
        }else{
            min = word2.length();
        }
        for(int i = 0 ; i < min ; i++){
            s = s + word1.charAt(i);
            s = s + word2.charAt(i);

        }
        if(min < word1.length()){
            s = s + word1.substring(min);
        }else{
            s = s + word2.substring(min);
        }
        return s;
    }
}
