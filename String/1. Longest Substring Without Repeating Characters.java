//https://leetcode.com/problems/longest-substring-without-repeating-characters/
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans=0;
        int l=0;
        Map<Character,Integer> map=new HashMap<>();
        for(int r=0;r<s.length();r++){
         char c=s.charAt(r);
         if(map.containsKey(c)) l=Math.max(l,map.get(c)+1);
         map.put(c,r);
         ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}
