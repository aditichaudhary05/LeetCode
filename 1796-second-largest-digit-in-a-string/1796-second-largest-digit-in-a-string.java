class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second=-1;
        for(int i=0; i<s.length(); i++){
            int digit = s.charAt(i) - '0';
            if(digit<=9 && digit>=0){
                if(digit > largest) {
                    second = largest;
                    largest = digit;
                }
                else if(digit < largest && digit > second) {
                    second = digit;
                }
            } 
        }
        return second;
    }
}