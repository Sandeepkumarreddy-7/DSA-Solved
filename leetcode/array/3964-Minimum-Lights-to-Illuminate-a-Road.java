
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Greedy placement
        int active = 0;
        int count = 0;
        int coveredUntil = -1;

        for (int i = 0; i < n; i++) {

            active += diff[i];

            // Already covered by an existing or newly added bulb
            if (active > 0 || i <= coveredUntil) {
                continue;
            }

            // Place new bulb at i+1 if possible
            int pos = Math.min(n - 1, i + 1);

            count++;

            // New bulb covers pos-1 to pos+1
            coveredUntil = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}
