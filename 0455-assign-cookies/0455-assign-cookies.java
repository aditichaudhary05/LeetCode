import java.util.Arrays;
// class Solution {
//     public int findContentChildren(int[] g, int[] s) {
//         Arrays.sort(g);
//         Arrays.sort(s);
//         int count=0;
//         int i=0;
//         int j=0;
//         while(i<g.length && j < s.length){
//             if(g[i]<=s[j]){
//             i++;
//             count++;
//             j++;
//         }else{
//             j++;
//         }
//         }
//         return count;
//     }
// }

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int i = g.length - 1;
        int j = s.length - 1;
        int count = 0;

        while (i >= 0 && j >= 0) {

            if (s[j] >= g[i]) {
                count++;
                j--;
            }

            i--;
        }

        return count;
    }
}