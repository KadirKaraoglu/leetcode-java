class Solution {
    public String reverseWords(String s) {
     List<String> words = List.of(s.strip().split("\\s+"));
     List<String> rw = new ArrayList<>();
      for(int i = words.size()-1 ; i>=0 ;i--){
        if(!words.get(i).equals(" ")){
        rw.add(words.get(i));
      }}
        return String.join(" ",rw);
    }
}
