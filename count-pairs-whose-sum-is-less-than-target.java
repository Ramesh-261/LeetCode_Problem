class Solution {
    public int countPairs(List<Integer> nums, int target) {vs
        int cnt = 0;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {  // FIXED
                if (nums.get(i) + nums.get(j) < target) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
}