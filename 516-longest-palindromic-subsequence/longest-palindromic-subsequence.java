class Solution {
    public int longestPalindromeSubseq(String s) {
        StringBuilder s1 = new StringBuilder(s);
        s1 = s1.reverse();
        int n1 = s.length(), n2 = s1.length();
        int[][] dp = new int[n1+1][n2+1];
        for(int i=n1-1;i>=0;i--){
            for(int j=n2-1;j>=0;j--){
                if(s.charAt(i) == s1.charAt(j))
                dp[i][j] = 1 + dp[i+1][j+1];
                else
                dp[i][j] = Math.max(dp[i+1][j], dp[i][j+1]);
            }
        }
        return dp[0][0];
    }
}