class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n1 = str1.length(), n2 = str2.length();
        int[][] dp = new int[n1+1][n2+1];
        for(int i=n1-1;i>=0;i--){
            for(int j=n2-1;j>=0;j--){
                if(str1.charAt(i) == str2.charAt(j))
                dp[i][j] = 1 + dp[i+1][j+1];
                else
                dp[i][j] = Math.max(dp[i+1][j], dp[i][j+1]);
            }
        }
        int x=0, y=0;
        StringBuilder ans  = new StringBuilder();
        while(x<n1 && y<n2){
            if(str1.charAt(x) == str2.charAt(y)){
                ans.append(str1.charAt(x));
                x++;
                y++;
            }
            else{
                if(dp[x+1][y] > dp[x][y+1]){
                    ans.append(str1.charAt(x));
                    x++;
                }
                else{
                    ans.append(str2.charAt(y));
                    y++;
                }
            }
        }
        while(x<n1){
            ans.append(str1.charAt(x));
            x++;
        }
        while(y<n2){
            ans.append(str2.charAt(y));
            y++;
        }
        return ans.toString();
    }
}