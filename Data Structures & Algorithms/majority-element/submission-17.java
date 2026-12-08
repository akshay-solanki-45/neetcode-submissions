class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int elt = 0;
        for(int i = 0; i < nums.length; i++){
            if(count == 0){
                count = 1;
                elt = nums[i];
            } else if(nums[i] == elt){
                count++;
            }else{
                count--;
            }
        }
        int count1 = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == elt){
                count++;
            }
            if(count > nums.length/2){
                return elt;
            }
        }
        return -1;
    }
}