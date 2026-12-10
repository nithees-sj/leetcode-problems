class Solution {
    public int findGCD(int[] nums) {
        int max = nums[0];
        int min = nums[0];

        for(int n: nums){
            min = Math.min(min,n);
            max = Math.max(n,max);
        }

        while(max!=0){
            int temp = max;
            max = min%temp;
            min = temp;
        }
        return min;
        
    }
}