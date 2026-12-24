class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for(int i = 0; i < jewels.length(); i++){
            for(int k = 0; k < stones.length(); k++){
                if(jewels.charAt(i) == stones.charAt(k)){
                    count++;
                }
            }
        }
        return count;
    }
}