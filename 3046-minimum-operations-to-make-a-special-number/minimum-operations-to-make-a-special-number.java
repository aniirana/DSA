
class Solution {
    public int minimumOperations(String num) {

        int n = num.length();
        int ans = n;

        String[] patterns = {"00", "25", "50", "75"};

        for (String pattern : patterns) {

            int second = -1;
            int first = -1;

            for (int i = n - 1; i >= 0; i--) {

                if (second == -1 &&
                    num.charAt(i) == pattern.charAt(1)) {
                    second = i;
                }
                else if (second != -1 &&
                         num.charAt(i) == pattern.charAt(0)) {
                    first = i;
                    break;
                }
            }

            if (first != -1) {
                ans = Math.min(ans, n - first - 2);
            }
        }

        // Special case: make the number zero
        if (num.contains("0")) {
            ans = Math.min(ans, n - 1);
        }

        return ans;
    }
}
