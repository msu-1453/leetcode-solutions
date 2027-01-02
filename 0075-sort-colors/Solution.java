class Solution {
    public void sortColors(int[] nums) {
        int zero = 0;
        int one = 0;
        int two = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) zero++;
            else if(nums[i] == 1) one++;
            else if(nums[i] == 2) two++;
        }
        for(int j = 0; j < nums.length; j++){
            if(j < zero) nums[j] = 0;
            else if( j < zero + one) nums[j] = 1;
            else nums[j] = 2;
        }

    }
}