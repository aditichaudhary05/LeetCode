class Solution {
    public boolean isSubsequence(String s, String t) {
        int n=s.length();
        int i=0;
        int j=0;
        while(i<n && j < t.length()){
            if(s.charAt(i) == t.charAt(j)){
                i++;
                j++;
            }else{
                j++;
            }
        }
        if(i == s.length()){
            return true;
        }else{
            return false;
        }
    }
}