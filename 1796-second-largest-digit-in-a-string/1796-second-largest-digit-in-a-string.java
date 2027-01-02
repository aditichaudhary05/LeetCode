class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> res=new HashSet<>();
        for(int i=0; i<s.length(); i++){
            int digit = s.charAt(i) - '0';
            if(digit<=9 && digit>=0 && !res.contains(digit)){
                res.add(digit);
            }
        }
        ArrayList<Integer> list = new ArrayList<>(res);
        Collections.sort(list, Collections.reverseOrder());
        return list.size()<2?-1:(list.get(1));
    }
}