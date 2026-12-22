class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> hash = new HashSet<>(nums.length);
        boolean seen = false;
        for (int num : nums) {
            if (hash.contains(num)) {
                seen = true;
            }
            hash.add(num);
        }
        return seen;

    }
}