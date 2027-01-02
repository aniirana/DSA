
class Solution {
    public int subarrayLCM(int[] nums, int k) {

        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            int lcm = 1;

            for (int j = i; j < n; j++) {

                // If element does not divide k,
                // this subarray cannot have LCM = k
                if (k % nums[j] != 0) {
                    break;
                }

                lcm = (lcm / gcd(lcm, nums[j])) * nums[j];

                if (lcm == k) {
                    count++;
                }
            }
        }

        return count;
    }

    private int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
