class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        Arrays.sort(candidates);

        solve(candidates, target, 0, curr, res);

        return res;
    }

    private void solve(int[] arr, int target, int i,
                       List<Integer> curr, List<List<Integer>> res) {

        // Target reached
        if(target == 0) {
            res.add(new ArrayList<>(curr));
            return;
        }

        for(int j = i; j < arr.length; j++) {

            if(arr[j] > target)
                break;

            // Include
            curr.add(arr[j]);

            // Same element can be used again
            solve(arr, target - arr[j], j, curr, res);

            // Backtrack
            curr.remove(curr.size() - 1);
        }
    }
}