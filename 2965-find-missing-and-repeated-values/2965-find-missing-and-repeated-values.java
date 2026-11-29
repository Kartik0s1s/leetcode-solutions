class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {

      int n = grid.length * grid[0].length;

      int missing = -1;
      int repeated = -1;

      int freq []= new int [n+1];

      for(int [] arr : grid){
        for(int num : arr){
            freq[num]++;
        }
      }

      for(int i=1; i<=n; i++){
        if(freq[i]==2){
            repeated=i;
        }

        if(freq[i]==0){
            missing=i;
        }

      }
    return new int [] {repeated, missing};
    }
}