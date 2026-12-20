class Solution {
    public int findNumbers(int[] nums) {
        int digits = 0;
        int even = 0;

        for(int i = 0; i < nums.length; i++){
            int number = nums[i];

            while(number > 0){
                number = number / 10;
                digits++;
            }

            if(digits % 2 == 0){
                even++;
            }

            digits = 0;
        }

        return even;
    }
}