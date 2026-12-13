class Solution {
    public boolean isPalindrome(String s) {
        char[] clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase().toCharArray();
        
        int j = clean.length -1;
        for(int i = 0; i < clean.length/2 ; i++){
            if (clean[i] != clean[j]){
                return false;
            }
            j--;
        }
        return true;
    }
}
