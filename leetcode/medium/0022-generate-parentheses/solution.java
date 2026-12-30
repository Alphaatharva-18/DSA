class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> list = new ArrayList<>();

        generate(n, 0, 0, "", list);

        return list;
    }

    public void generate(int n, int open, int close,
                         String str, List<String> list) {

        // Base case
        if (open == n && close == n) {
            list.add(str);
            return;
        }

        // Choice 1
        if (open < n) {
            generate(n, open + 1, close, str + "(", list);
        }

        // Choice 2
        if (close < open) {
            generate(n, open, close + 1, str + ")", list);
        }
    }
}