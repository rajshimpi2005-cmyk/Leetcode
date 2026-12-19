class Solution {
    public String largestOddNumber(String num) {
        int i;
        int inx = -1;
        for( i = num.length()-1;i>=0 ; i--){
            if((num.charAt(i) - 48)% 2 == 1){
                inx= i;
                break;
            }
        }
        if(inx== -1){
            return "";
        }
        int j = 0;
        while(j <= inx && num.charAt(j)== 48){
            j++;
        }

        return num.substring(j , inx+1);
    }
}