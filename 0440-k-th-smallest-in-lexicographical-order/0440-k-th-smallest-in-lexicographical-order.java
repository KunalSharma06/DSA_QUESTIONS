class Solution {
    public int findKthNumber(int n, int k) {
        int curr = 1;
        k--;
        while(k > 0){
            int count = 0;
            long first = curr;
            long last = curr + 1;
            while(first <= n){
                count += Math.min(n + 1, last) - first;
                first *= 10;
                last *= 10;
            }
            if(count <= k){
                curr++;
                k -= count;
            }else{
                curr *= 10;
                k--;
            }
        }
        return curr;
    }
}