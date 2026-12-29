class Solution {
    public int removeElement(int[] nums, int val) {
        int[] newNums = new int[nums.length];
        int k = 0;
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] != val){
                newNums[k] = nums[i];
                k++;
            } 
        }
        
    for (int i = 0; i < k; i++) {
        nums[i] = newNums[i];
    }
        /*System.arraycopy(newNums, 0, nums, 0, k);*/
        return k;
    }
}