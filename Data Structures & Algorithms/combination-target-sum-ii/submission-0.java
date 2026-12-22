class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<List<Integer>>res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(nums);
        

        solve(nums,0,target,res,curr);
        return res;
    }

    public void solve(int nums[],int i,int 
        target,List<List<Integer>>res,List<Integer> curr){

            if(target==0){
                res.add(new ArrayList<>(curr));
                return;
            }
            if(target<0 || i>=nums.length){
                return ;
            }
            curr.add(nums[i]);
            solve(nums,i+1,target-nums[i],res,curr);
            curr.remove(curr.size()-1);

            while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
                i++;
            }
            solve(nums,i+1,target,res,curr);
    }
}
