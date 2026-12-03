class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        
        int start = Math.max(0, k-nums2.length);
        int end = Math.min(k, nums1.length);
        
        int [] best = new int [k];

        for(int i=start ; i<= end; i++){
            int a [] = maxSequence(nums1, i);
            int b [] = maxSequence(nums2, k-i);

            int candidate [] = merge(a,b);

            if(greater(candidate ,0, best, 0 )){
                best = candidate;
            }

        }
    return best;
    }

    public int [] maxSequence(int nums [], int k){
        int stack[] = new int [k];
        int remove = nums.length-k ; 
        int top =-1;

       for(int num : nums){
          while(top != -1 &&  stack[top] < num  && remove  > 0) {
            top--;
            remove--;
          }

          if(top+1 < k){
            stack[++top]= num;
          }else {
            remove--;
          }
       }
    return stack;
    }

    public int [] merge(int [] a , int [] b ){
         
         int i =0; 
         int j = 0; 
         int k = 0; 

         int ans [] = new int[a.length + b.length];

         while(i<a.length && j<b.length){
            if( greater (a, i, b,j)){
                ans[k++] = a[i++];
            }else {
                ans[k++]=b[j++];
            }
         }

         while(i<a.length)
         {
            ans[k++] = a[i++];
         }

        while(j<b.length)
         {
            ans[k++] = b[j++];
         }

         return ans;

    }

    public boolean greater(int a [] , int i , int b [] , int j){
      
      
       
       while(i<a.length && j<b.length && a[i] == b[j] ){
             i++;
             j++;
       }

       if(j==b.length){
        return true;
       }
       
       if(i==a.length){
        return false;
       }
       
       return a[i] > b[j];

    }

}