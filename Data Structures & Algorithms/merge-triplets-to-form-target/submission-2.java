class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] check = new boolean[3];

        for(int[] triplet: triplets){
            boolean flag = true;

            for(int i = 0; i < 3; i++){
                if(triplet[i] > target[i]) {
                    flag = false;
                    break;
                }
            }

            if(flag){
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
