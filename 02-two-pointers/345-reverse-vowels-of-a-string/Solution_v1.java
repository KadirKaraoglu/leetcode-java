class Solution {
    public String reverseVowels(String s) {
    String vowels = "aeiouAEIOU";
    char[] sarray= s.toCharArray();
    
    ArrayList<Integer> ints = new ArrayList<>();
    for(int i = 0 ; i < sarray.length ; i++){
        if( vowels.indexOf(sarray[i]) != -1){
            ints.add(i);
            
        }
    }
    for(int i = 0 ; i<ints.size()/2; i++){
        char a = sarray[ints.get(i)];
        sarray[ints.get(i)] = sarray[ints.get(ints.size()-1-i)];
        sarray[ints.get(ints.size()-1-i)] = a;
    }     
    return new String(sarray);
    }
}
