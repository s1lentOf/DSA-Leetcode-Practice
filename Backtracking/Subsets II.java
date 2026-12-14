/*
    My approach is to use backtracking to generate the power set of the given array. To omit duplicate subsets, I skip the unnecessary
    backtracking when the current value equals the previous value in the array. I initially sort the given array to be able to satisfy
    the duplicates constraints in a more efficient way.

    For each value in the array, I basically append it to the left of each possible subset with numbers to the right.

    Time Complexity: O(n * 2^n)
    Space Complexity: O(n)
*/

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        Arrays.sort(nums);

        backtrack(nums, 0, results, new ArrayList<>());

        return results;
    }

    public void backtrack(int[] nums, int index, List<List<Integer>> results, List<Integer> currSubset) {
        List<Integer> copy = new ArrayList<>();
        for (Integer num : currSubset) {
            copy.add(num);
        }
        results.add(copy);

        for (int i = index; i < nums.length; i++) {
            if (i > index && nums[i] == nums[i - 1]) continue;

            currSubset.add(nums[i]);
            backtrack(nums, i + 1, results, currSubset);
            currSubset.removeLast();
        }
    }
}