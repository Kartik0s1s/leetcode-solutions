class Solution {
    public int[] rearrangeArray(int[] nums) {
        int positive [] = new int [nums.length/2];
        int negative [] = new int [nums.length/2];
       
        int i=0; 
        int j=0;
        for(int num : nums){
            if(num > 0){
                positive[i++]=num;
            }else {
                negative[j++]=num;
            }
        }

        i=0;
        
        for(int k = 0; k<nums.length/2; k++){
            nums[i++]= positive[k];
            nums[i++]= negative[k];
        }
        return nums;
    }
}