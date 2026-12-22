import java.util.Arrays;

class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        int count = 1;
        int  max = 1;
        int majority = nums[0];

        for(int i = 0; i < nums.length - 1; i++){

            if(nums[i] == nums[i + 1]){
                count++;
            }
            else{
                count = 1;
            }

            if(count > max){
                max = count;
                majority = nums[i];
            }

        }
        return majority;
    }
}