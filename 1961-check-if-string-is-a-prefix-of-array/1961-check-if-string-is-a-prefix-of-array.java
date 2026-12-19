class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        for(int i = 0; i < words.length; i++){
            String word = words[i];
            str.append(word);
            if(str.toString().equals(s)){
                return true;
            }
            if(str.length() > s.length()){
                return false;
            }
        }
        return false;
    }
}