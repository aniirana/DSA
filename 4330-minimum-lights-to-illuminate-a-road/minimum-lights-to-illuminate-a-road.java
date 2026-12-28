class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = i + Math.min(n - 1 - i, v);

                lights[i] = 0;
                lights[left] = Math.max(lights[left], right + 1);
            }
        }

        int reach = 0, count = 0;

        for (int i = 0; i < n; i++) {
            reach = Math.max(reach, lights[i]);

            if (i >= reach) {
                count++;
                reach = i + 3;
            }
        }

        return count;
    }
}