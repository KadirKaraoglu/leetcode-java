class Solution {
    public String reverseVowels(String s) {
    char[] c = s.toCharArray();
    String vowels = "aeiouAEIOU";
    int fp = 0;
    int sp = s.length()-1;
    while(fp <= sp ){
        if(vowels.indexOf(c[fp]) != -1 && vowels.indexOf(c[sp]) != -1 ){
            char temp = c[fp];
            c[fp]= c[sp];
            c[sp] = temp;
            fp++;
            sp--;
        }
        else if( vowels.indexOf(c[sp]) < 0){
            sp--;
        }
        else if(  vowels.indexOf(c[sp]) != -1){
            fp++;
        }

    }
    return new String(c);
    }
}
