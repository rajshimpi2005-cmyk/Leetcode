class Solution {
    static void solve(int[] candidate, int target, int index, List<List<Integer>> ans, List<Integer> output) {
        if (target == 0) {
            ans.add(new ArrayList<>(output));
            return;
        }
        if (target < 0 || index >= candidate.length) {
            return;
        }

        // include 
        output.add(candidate[index]);
        solve(candidate, target - candidate[index], index + 1, ans, output);
        output.remove(output.size() - 1);

       
        while (index + 1 < candidate.length && candidate[index] == candidate[index + 1]) {
            index++;
        }
        
        // exclude
        solve(candidate, target, index + 1, ans, output);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); 
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, target, 0, ans, new ArrayList<>());
        return ans;
    }
}