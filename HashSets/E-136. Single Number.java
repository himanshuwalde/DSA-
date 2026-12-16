class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele : nums){
            if(set.contains(ele)){
                set.remove(ele);
            }
            else{
                set.add(ele);
            }
        }
        return set.iterator().next();
    }
}

// class Solution {
//     public int singleNumber(int[] nums) {
//         int single = 0;
//         for(int ele : nums){
//             single = single ^ ele;
//         }
//         return single;
//     }
// }

// class Solution {
//     public int singleNumber(int[] nums) {
//         Arrays.sort(nums);
//         int n = nums.length;
//         for(int i=0; i<n-1; i+=2){
//             if(nums[i] != nums[i+1]){
//                 return nums[i];
//             }
//         }
//         return nums[n-1];
//     }
// }
