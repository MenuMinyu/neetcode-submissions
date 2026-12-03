class Solution {
    public boolean isPalindrome(String s) {
        //goal: make copy of string, reverse it then compare
        //make stringbuilder
        //iterate over string in reverse and add characters each loop
        //compare copy and original

        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        for(int i = 0; i < s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb2.append(s.charAt(i));
            }
        }
        for(int i = s.length() - 1; i >= 0; i--){
            if(Character.isLetterOrDigit(s.charAt(i)))
            sb.append(s.charAt(i));
        }
        System.out.println(sb.toString());
        System.out.println(sb2.toString());

        if(sb2.toString().equalsIgnoreCase(sb.toString())){
            return true;
        }
        return false;
    }
}
