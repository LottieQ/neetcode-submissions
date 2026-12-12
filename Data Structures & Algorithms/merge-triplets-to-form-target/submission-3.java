class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] check = new boolean[3];

        for(int[] triplet: triplets){
            if(triplet[0] <= target[0] && 
                triplet[1] <= target[1] && 
                triplet[2] <= target[2]){
                for(int j = 0; j < 3; j++){
                    if(triplet[j] == target[j]){
                        check[j] = true;
                    }
                }
                if(check[0] && check[1] && check[2]) return true;
            }
        }

        return false;
    }
}
