class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
         String result = "";

        for(int j = 0; j < m; j++){
            for(int i = 0; i < n; i++){
                if(j >= strs[i].length() || strs[i].charAt(j) != strs[0].charAt(j)){
                   return result;      
                }
            }
            result = result + strs[0].charAt(j);
        }
        return result;
    }
}