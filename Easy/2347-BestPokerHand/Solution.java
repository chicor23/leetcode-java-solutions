import java.util.Arrays;

class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        Arrays.sort(ranks);
        boolean isFlush = false;
        int count = 1; 
        int maxCount = 1;
        for(int i = 0; i < suits.length - 1; i++){
            if(suits[i] == suits[i+1]){
                isFlush = true;
            }
            else{
                isFlush = false;
                break;
                
            }
            
        }
        if(isFlush == true){
            return "Flush";
        }

        for(int k = 0; k < ranks.length - 1; k++){
            if(ranks[k] == ranks[k+1]){
                count++;
            }
            else{
                count = 1;
            }
            if(count > maxCount){
                maxCount = count;
            }
        }
        

        if (maxCount >= 3){
            return "Three of a Kind";
        } 
        if(maxCount == 2){
            return "Pair";
        }
        
        return "High Card";
    }
}