class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> list = new ArrayList<>();
        int max = candies[0];
        for(int i = 0 ; i < candies.length ; i++){
            if (max < candies[i]){
                max = candies[i];
            }
        }
        for(int i = 0 ; i < candies.length ; i++){
            if(candies[i]< max - extraCandies){
                list.add(false);
            }else{
                list.add(true);
            }
        }
        return list;
    }

}
