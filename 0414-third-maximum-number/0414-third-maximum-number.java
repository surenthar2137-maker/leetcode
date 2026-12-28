class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int max=nums[nums.length-1];
        int count =1;
        if(nums.length==2 || nums.length==1) {
            return nums[nums.length-1];
        }
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]<max) {
                max=nums[i];
                count++;
             }
             if(count==3){
                break;
             }
             
        }
        if(count==2) return nums[nums.length-1];
        return max;

        
        
    }
}