/*
    My approach is to use backtracking method to generate all possible combinations of the letters from the given list. For each digit, I
    iterate over all letters assigned to it, pick one at a time and move forward. When the end is reached, the current String is added
    to the result list.

    Time Complexity: 4^n
    Space Complexity: n
*/

class Solution {
    public List<String> letterCombinations(String digits) {
        HashMap<String, List<String>> phone = new HashMap<>();

        List<String> temp = new ArrayList<>();
        temp.add("a");
        temp.add("b");
        temp.add("c");
        phone.put("2", temp);

        temp = new ArrayList<>();
        temp.add("d");
        temp.add("e");
        temp.add("f");
        phone.put("3", temp);

        temp = new ArrayList<>();
        temp.add("g");
        temp.add("h");
        temp.add("i");
        phone.put("4", temp);

        temp = new ArrayList<>();
        temp.add("j");
        temp.add("k");
        temp.add("l");
        phone.put("5", temp);

        temp = new ArrayList<>();
        temp.add("m");
        temp.add("n");
        temp.add("o");
        phone.put("6", temp);

        temp = new ArrayList<>();
        temp.add("p");
        temp.add("q");
        temp.add("r");
        temp.add("s");
        phone.put("7", temp);

        temp = new ArrayList<>();
        temp.add("t");
        temp.add("u");
        temp.add("v");
        phone.put("8", temp);

        temp = new ArrayList<>();
        temp.add("w");
        temp.add("x");
        temp.add("y");
        temp.add("z");
        phone.put("9", temp);

        List<String> result = new ArrayList<>();

        backtracking(result, phone, digits, new StringBuilder(), 0);

        return result;
    }

    public void backtracking(List<String> result, Map<String, List<String>> phone, String digits, StringBuilder builder, int index) {
        if (index >= digits.length()) {
            result.add(builder.toString());
            return;
        }

        List<String> letters = phone.get(String.valueOf(digits.charAt(index)));
        for (String letter : letters) {
            builder.append(letter);
            backtracking(result, phone, digits, builder, index + 1);
            builder.deleteCharAt(builder.length() - 1);
        }
    }
}