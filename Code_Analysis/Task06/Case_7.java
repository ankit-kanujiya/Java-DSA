import java.util.ArrayList;

class Solution {

    public ArrayList<Integer> rotation(int n) {

        int[] ans = new int[n];
        int[] bit = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            bit[i] += 1;

            int j = i + (i & -i);
            if (j <= n) {
                bit[j] += bit[i];
            }
        }

        int head = 0;

        for (int k = 1; k <= n; k++) {

            int m = n - k + 1;
            int rank = (head + k % m) % m;

            int pos = findKth(bit, n, rank + 1);
            ans[pos - 1] = k;

            update(bit, n, pos, -1);

            if (m > 1) {
                head = rank % (m - 1);
            }
        }

        ArrayList<Integer> result = new ArrayList<>(); //

        for (int x : ans) {
            result.add(x);
        }

        return result;
    }

    void update(int[] bit, int n, int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += i & -i;
        }
    }

    int findKth(int[] bit, int n, int k) {

        int pos = 0;

        for (int i = Integer.highestOneBit(n); i > 0; i >>= 1) {

            if (pos + i <= n && bit[pos + i] < k) {
                k -= bit[pos + i];
                pos += i;
            }
        }

        return pos + 1;
    }
}
