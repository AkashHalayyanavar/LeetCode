class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        int n = s.length();
        int begin = 0;
        int end = 0;

        int count=0;
        int maxCount=0;

        Set<Character> set = new HashSet<>();

        while (end < n) {
            char ch = s.charAt(end);
            
            while (set.contains(ch)) {
                set.remove(s.charAt(begin));
                begin++;
            }

            end++;
            set.add(ch);
            count = end-begin;
            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}