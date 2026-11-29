class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int a =0;
        int[] padded = new int[flowerbed.length + 2];
        System.arraycopy(flowerbed, 0, padded, 1, flowerbed.length);
        for(int i=1 ; i <padded.length-1; i++){
            if(padded[i] == 0 && padded[i-1]==0 && padded[i+1]==0){
                a++;
                padded[i]=1;
            }
        }
        return a>=n;
        
        
    }
}
