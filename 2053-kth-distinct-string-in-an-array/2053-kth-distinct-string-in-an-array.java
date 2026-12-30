class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        int m = 0;
        for(int i = 0; i < arr.length; i++){
            int val = map.get(arr[i]);
            if(val == 1){
                m++;
            }
            if(val == 1 && m == k){
                return arr[i];
            }
        }
        return "";
    }
}