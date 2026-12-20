class Solution {
    public int maximumWealth(int[][] accounts) {
        int current = 0;
        int wealth = 0;
        for(int i = 0; i < accounts.length; i++){
            
            for(int k = 0; k < accounts[i].length; k++){
                current += accounts[i][k]; 
                if(current > wealth){
                    wealth = current;
                }
            }
            current = 0;
        }
        return wealth;
    }
}