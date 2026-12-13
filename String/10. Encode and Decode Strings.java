//https://neetcode.io/problems/string-encode-and-decode/question
https://leetcode.com/problems/encode-and-decode-strings/
public class Codec {

    // Encodes a list of strings to a single string.
    public String encode(List<String> strs) {
     StringBuilder sb=new StringBuilder();
     for(String str:strs){
        sb.append(str.length()).append('#').append(str);
     }
    return sb.toString();   
    }

    // Decodes a single string to a list of strings.
    public List<String> decode(String str) {
    List<String> ans=new ArrayList<>();
     int i=0;
     while(i<str.length()){
        int j=i;
        while(str.charAt(j)!='#') j++;
       // int len=0;
       int len=Integer.parseInt(str.substring(i,j));
        ans.add(str.substring(j+1,j+1+len));
        i=j+1+len;
     }
     return ans;   
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(strs));
