class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length == 0) return 0;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int max_length = 0;
        for(int num : set){
            if(!set.contains(num-1)){
                int current_length = 1;
                int current_num = num;
                while(set.contains(current_num+1)){
                    current_num++;
                    current_length++;
                }
                max_length = Math.max(max_length, current_length);
            }
        }
        return max_length;
    }
}
