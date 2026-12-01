class Solution {
    private void helper(int []nums, int idx, List<List<Integer>> ans){
        int n = nums.length;
        if(idx == n){
        List<Integer> list = new ArrayList<>();
           for(int num : nums){
            list.add(num);
           }
            ans.add(list);
            return;
        }
        HashSet<Integer> Set = new HashSet<>();

        for(int i = idx; i < n; i++){
            if(Set.contains(nums[i])) continue;
            Set.add(nums[i]);

            swap(i, idx, nums);
            helper(nums, idx + 1, ans);
            swap(i, idx, nums);
        }
    }

    public void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(nums, 0, ans);
        return ans;
    }
}