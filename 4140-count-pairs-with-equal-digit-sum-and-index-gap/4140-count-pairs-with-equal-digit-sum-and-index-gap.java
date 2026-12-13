class Solution {
    public int digitSum(int n){
        int sum = 0;
        while(n > 0){
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long count = 0;
        for(int i = 0; i < nums.length; i++){
            if(i >= d){
                int sum = digitSum(nums[i - d]);
                map.put(sum, map.getOrDefault(sum , 0) + 1);
            }
            int sum = digitSum(nums[i]);
            count += map.getOrDefault(sum, 0);
        }
        return count;
    }
}