class Solution {
    public String reverseWords(String s) {
    int fp = s.length()-1;
    int sp = 0;
    char[] c = s.toCharArray();
    StringBuilder sb = new StringBuilder();
    while(fp>=0){
        if(c[fp] != ' '){
            sp = fp;
            while( fp>=0 && c[fp] != ' ' ){
                fp--;
            }
            sb.append(s.substring(fp+1,sp+1)+ " ");
        }
        fp--;
    }
    return sb.toString().strip();
    }

}
