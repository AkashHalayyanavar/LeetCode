class Solution {
    public String longestPalindrome(String s) {

        int beginIndex=0;
        int endIndex=0;

        int n = s.length();

        // the first index points to the start index of the string, and the second index to the end index of the string (both inclusive)
        boolean [][] dp = new boolean[n][n];

        // fill in the first diagonal
        for (int i=0; i<n; i++) {
            dp[i][i] = true;
            beginIndex = i;
            endIndex = i;
        }

        // fill in the second diagonal
        for(int i=0; i<n-1; i++) {
            
            if (s.charAt(i) == s.charAt(i+1)) {
                dp[i][i+1] = true;
                beginIndex = i;
                endIndex = i+1;
            }

            else
                dp[i][i+1] = false;
        }
        
        // fill in other diagonals (Diagonally only the upper part, as end should be >= start)
        for (int k=2; k<n; k++) {
            for (int i=0; i<n-k; i++) {
                int j = i+k;

                if (s.charAt(i) == s.charAt(j) && dp[i+1][j-1] == true) {
                    dp[i][j] = true;
                    beginIndex = i;
                    endIndex = j;
                }

                else
                    dp[i][j] = false;
            }
        }

        return s.substring(beginIndex, endIndex+1);
    }
}