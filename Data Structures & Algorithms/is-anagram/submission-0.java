class Solution {
    public boolean isAnagram(String s, String t) {
        //To solve this compare both characters in the two strings
        //two hashmaps can be made that stores characters
        //at the end compare hashmaps

        HashMap<Character, Integer> h1 = new HashMap<>();
        HashMap<Character, Integer> h2 = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            char ch2 = t.charAt(i);
            h1.put(ch,h1.getOrDefault(ch,0) + 1);
            h2.put(ch2,h2.getOrDefault(ch2,0) + 1);
        }
        if(h1.equals(h2)){
            return true;
        }
        return false;
    }
}
