class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!= goal.length()){
            return false;
        }
        int n = s.length();
        String NewString = s + s;
        
        return NewString.contains(goal);
    }
}