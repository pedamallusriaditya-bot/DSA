class Solution {
    public int[] runningSum(int[] nums) {
        int len=nums.length;
        int[] sum=new int[len];
        for(int i=0;i<len;i++){
            if(i!=0){
                sum[i]=nums[i]+sum[i-1];
            }
            else{
                sum[i]=nums[i];
            }
        }
        return sum;
    }
}