class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] arr= new int[26];

        for(int i=0; i<magazine.length(); i++){
            char ch=magazine.charAt(i);
            arr[ch - 'a']++;
        }
        for(int j=0; j<ransomNote.length(); j++){
            char ch=ransomNote.charAt(j);
            arr[ch - 'a']--;
            if(arr[ch - 'a'] < 0){
                return false;
            }
        }
        return true;
    }
}