class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
  List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(1, k, n, current, result);

        return result;
    }

    private void backtrack(int start, int k, int target,
                           List<Integer> current,
                           List<List<Integer>> result) {

        // Found a valid combination
        if (current.size() == k && target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Stop if we have selected too many numbers
        if (current.size() >= k || target <= 0) {
            return;
        }

        // Try numbers from start to 9
        for (int i = start; i <= 9; i++) {

            if (i > target) {
                break;
            }

            current.add(i);

            backtrack(i + 1, k, target - i, current, result);

            // Backtracking
            current.remove(current.size() - 1);
        }       
    }
}