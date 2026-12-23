class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        solve(0, nums, list, res);
        return res;
    }

    public void solve(int idx, int nums[], List<Integer> curr,
                      List<List<Integer>> res) {

        if (idx == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        // add
        curr.add(nums[idx]);
        solve(idx + 1, nums, curr, res);

        while (idx + 1 < nums.length && nums[idx] == nums[idx + 1]) {
            idx++;
        }

        // remove
        curr.remove(curr.size() - 1);
        solve(idx + 1, nums, curr, res);
    }
}