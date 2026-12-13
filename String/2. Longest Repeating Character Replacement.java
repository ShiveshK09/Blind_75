//https://leetcode.com/problems/longest-repeating-character-replacement/
class Solution {
    public int characterReplacement(String s, int k) {
        int ans=0,max=0;
        int l=0;
        int[] cnt=new int[128];
        for(int r=0;r<s.length();r++){
            max=Math.max(max,++cnt[s.charAt(r)-'A']);
            while((r-l+1)-max>k) max=Math.max(max,cnt[s.charAt(l++)-'A']--);
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}
