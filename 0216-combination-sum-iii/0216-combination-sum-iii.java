class Solution {
    private void helper(int k, int i, List<Integer> ans, List<List<Integer>> result, int target){
        if(target == 0 && ans.size() == k){
            result.add(new ArrayList<>(ans));
            return;
        }

        if(i > 9) return;
        if(i <= target){
            ans.add(i);
            helper(k, i + 1, ans, result, target - i);
            ans.remove(ans.size() - 1);
        }
        helper(k, i + 1, ans, result, target);
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        helper(k, 1, new ArrayList<>(), result, n);
        return result;
    }
}