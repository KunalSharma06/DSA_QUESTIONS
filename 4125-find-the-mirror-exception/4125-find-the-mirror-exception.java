class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = -1;
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }
        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            int rev = 0;
            while(num != 0){
                int digit = num % 10;
                rev = rev * 10 + digit;
                num /= 10;
            }
            if(!set.contains(rev)){
                ans = nums[i];
            }
        }
        return ans;
    }
}