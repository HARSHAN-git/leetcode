//https://www.geeksforgeeks.org/problems/rearrange-characters4649/1
//to hell with math problems
//without the formula you cannot solve this sum
class Solution {
    public boolean canRearrange(String s) {
        int[] freq = new int[26];
        
        int maxFreq = 0;
        
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
            maxFreq = Math.max(maxFreq, freq[c - 'a']);
        }
        //6/2=3 and 6+1/2 => 7/2=3 (see this is how the below ceil works)
        return maxFreq <= (s.length() + 1) / 2;
        // or maxFreq <= (int) Math.ceil(s.length() / 2.0)
    }
}
