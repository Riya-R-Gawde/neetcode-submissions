class Solution {
    public int removeElement(int[] nums, int val) {
       int k = 0;
       int[] ar1 = new int[nums.length];
       for(int i = 0; i < nums.length ; i++){
        if(nums[i] != val){
            ar1[k] = nums[i];
            k++;
        }
       } 
       for(int i = 0; i < k ; i++){
        nums[i] = ar1[i];
       }
       return k; 
    }
}