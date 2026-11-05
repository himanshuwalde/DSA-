class Solution {
    public int minMoves(int[] nums) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        for(int ele : nums){
            if(ele < min){
                min = ele;
            }
        }
        int moves = 0;
        for(int ele : nums){
            moves += ele - min; 
        }
        return moves;
    }
}
