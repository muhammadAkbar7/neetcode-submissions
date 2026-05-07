class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> holder = new HashMap<Integer, Integer>();
        int[] sol = new int[2];
        for (int i = 0; i < nums.length; i++) {
            holder.put(nums[i],i);
        }
        int remain = 0;
        int remainPos = 0;// maybe we dont need
        for (int i = 0; i < nums.length; i++) { //maybe keyset for omptimi 
            remain = target - nums[i];// watch out for negative numbers
            if ((holder.containsKey(remain) == true) && (holder.get(remain) != i)) {
                remainPos = holder.get(remain);
                sol[0] = i;
                sol[1] = remainPos;
                return sol;

            } // cant be the same number?can't be same position
        }
        return sol;
    }
}