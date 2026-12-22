class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> stack=new ArrayDeque<>();
        for(int i=0; i<num.length(); i++){
            while(!stack.isEmpty() && stack.peek() > num.charAt(i) && k>0){
                stack.pop();
                k--;
            }
            stack.push(num.charAt(i));
        }
        if(k!=0){
            while(k>0){
                stack.pop();
                k--;
            }
        }
        StringBuilder res=new StringBuilder();
        while(!stack.isEmpty()){
            res.append(stack.removeLast());
        }
        while(res.length() > 0 && res.charAt(0) == '0'){
            res.deleteCharAt(0);
        }

        return res.length() == 0 ? "0" : res.toString();
    }
}