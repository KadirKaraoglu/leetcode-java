class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] eth = new int[nums.length];
        eth[0]=1;

        int[] hte = new int[nums.length];
        hte[nums.length-1]=1;
        int[] result = new int[nums.length];
        for(int i = 1 ; i<nums.length ;i++){
            eth[i]= eth[i-1]*nums[i-1];
        }
        for(int i = nums.length-2 ; i>=0 ;i--){
            hte[i] =hte[i+1]*nums[i+1];
        }
        for(int i = 0 ; i<nums.length ;i++){
            result[i]=hte[i]*eth[i];
        }
    return result;
    }
}
