class Solution {
    public boolean isAnagram(String s, String t) {
        //the question wants me to compare two strings to see if it shares
        //the same characters no matter the order
        //to do this I need to count every character
        //this can be done with two hashmaps char + int to keep count 
        //of each character in a string
        //with a for loop I will count each char in the two different hashes then compare them

        HashMap<Character,Integer> h1 = new HashMap<>();
        HashMap<Character,Integer> h2 = new HashMap<>();
        if(s.length() != t.length()){
            return false;
        }
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            char c2 = t.charAt(i);
            h1.put(c,h1.getOrDefault(c,0) + 1); 
            //get or default gets current hashmap int count and adds to it
            h2.put(c2,h2.getOrDefault(c2,0) + 1);

        }

        if(h1.equals(h2) ){
            return true;
        }
    return false;
        
    }

}