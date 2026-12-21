class Solution {

    private void helper(int [] candidates, int target,  List<Integer> ans, List<List<Integer>> result, int i){
        int n = candidates.length;
        List<Integer> list = new ArrayList<>();
        if(i == n && target == 0){
            for(int num : ans){
                list.add(num);
            }
            result.add(list);
            return;
        }

        if(i == n)return;
        if(candidates[i] <= target){
            ans.add(candidates[i]);
            helper(candidates, target - candidates[i], ans, result, i);
            ans.remove(ans.size() - 1);
        }
        helper(candidates, target, ans, result, i + 1);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        helper(candidates, target, ans, result, 0);
        return result;
    }
}