class Solution {
    public List<Integer> majorityElement(int[] nums) {

      List<Integer> ans = new ArrayList<>();  

      int freq = nums.length / 3; 

      HashMap<Integer, Integer> map = new HashMap<>();

      for(int num : nums){
        map.put(num , map.getOrDefault(num , 0)+1);
      }

      for(Map.Entry<Integer, Integer> entry : map.entrySet()){
          int key = entry.getKey();
          int currfreq = entry.getValue();

          if(currfreq > freq ){
            ans.add(key);
          }
      }
    return ans;
    }
}