class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('b',0);
        map.put('a',0);
        map.put('l',0);  //twice
        map.put('o',0);  //twice
        map.put('n',0);
        for(int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if(map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            }
        }

        map.put('l',(map.get('l')/2));
        map.put('o',(map.get('o')/2));
        
        int ans = Math.min(Math.min(map.get('b'), map.get('a')),Math.min(map.get('l'), Math.min(map.get('o'), map.get('n'))
        ));

        return ans;
    }
}