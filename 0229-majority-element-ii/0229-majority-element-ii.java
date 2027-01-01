class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list=new ArrayList<>();
        Arrays.sort(nums);

        int count=1;
        for(int i=1;i<=nums.length;i++){
            if(i<nums.length && nums[i]==nums[i-1]){
                count++;
            }
            else{
                if(count>nums.length/3){
                    list.add(nums[i-1]);
                }
                count=1;
            }
        }
        return list;
    }
}