import java.util.Arrays;

class Solution {

    public int minTime(int[] times) {
        Arrays.sort(times);

        int n = times.length;
        long ans = 0;

        while (n > 3) {

            long a = 2L * times[0] + times[n - 2] + times[n - 1];

            long b = times[0] + 2L * times[1] + times[n - 1];

            ans += Math.min(a, b);

            n -= 2;
        }

        if (n == 3) {
            ans += times[0] + times[1] + times[2];
        } else if (n == 2) {
            ans += times[1];
        } else if (n == 1) {
            ans += times[0];
        }

        return (int) ans;
    }
}

/*
Given an array times[] of positive distinct integers, where times[i]
represents the time taken by the i-th person to cross a bridge. There
are n people standing on one side of the bridge. They have only one
torch, and the bridge cannot be crossed without it.
*/
//Bridge and Torch

