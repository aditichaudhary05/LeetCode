class Solution {
    public boolean backspaceCompare(String s, String t) {

        StringBuilder res1 = new StringBuilder();
        StringBuilder res2 = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == '#') {
                if (res1.length() > 0) {
                    res1.deleteCharAt(res1.length() - 1);
                }
            }
            else {
                res1.append(c);
            }
        }

        for (char c : t.toCharArray()) {
            if (c == '#') {
                if (res2.length() > 0) {
                    res2.deleteCharAt(res2.length() - 1);
                }
            }
            else {
                res2.append(c);
            }
        }

        return res1.toString().equals(res2.toString());
    }
}