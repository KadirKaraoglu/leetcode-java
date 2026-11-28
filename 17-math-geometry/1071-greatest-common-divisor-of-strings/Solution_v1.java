class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int max = Math.max(str1.length(),str2.length());
        int min = Math.min( str1.length(),str2.length());
        String a = str1.repeat(str2.length());
        String b = str2.repeat(str1.length());
        if (!(a.equals(b))){
            return "";
        }
        int kalan = min;
        int kalan2 = min;
        while(kalan != 0){
            kalan2= kalan;
            kalan = max%min;
            max = min;
            min = kalan;
            
        }
        String result = str1.substring(0,kalan2);
        return result;
    }
}
