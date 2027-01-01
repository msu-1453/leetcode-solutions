class Solution {
    public int majorityElement(int[] nums) {
        int x = (nums.length)/2;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int y = nums[i];
            if(map.containsKey(y)){
                map.put(y, map.get(y) + 1);
            }
            else map.put(nums[i], 1);
        }
        for(int j = 0; j < nums.length; j++){
            if(map.get(nums[j]) > x) return nums[j];        
            
        }
        return -1;
    }
}