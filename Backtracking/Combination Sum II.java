/*
    My approach is to use backtracking to iterate over all possible combinations, while also maintaining early exit when the 'currSum'
    becomes greater than the 'target'. To be able to maintain the early exit, I sort the given 'candidates' array initially, so the numbers
    gradaully increase, so when the number at the current index overflows the 'currSum' it means that all the numbers to the right 
    would do the same, hence we can exit from this path. Additionally, I skip the paths, where the starting number is the same as the 
    number before it in the 'candidates' array, because at that point we have already processed exactly the same path with the same number.

    Time Complexity: O(2^n)
    Space Complexity: O(n)
*/

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> allPaths = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, 0, new ArrayList<>(), allPaths);

        return allPaths;
    }

    public void backtrack(int[] candidates, int target, int index, int currSum, List<Integer> currentPath, List<List<Integer>> results) {
        if (currSum == target) {
            List<Integer> copy = new ArrayList<>();
            for (Integer num : currentPath) {
                copy.add(num);
            }
            results.add(copy);
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            if (i > index && candidates[i] == candidates[i - 1]) continue;
            if (currSum + candidates[i] > target) return;

            currentPath.add(candidates[i]);
            backtrack(candidates, target, i + 1, currSum + candidates[i], currentPath, results);
            currentPath.remove(currentPath.size() - 1);
        }
    }
}