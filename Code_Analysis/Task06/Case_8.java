
import java.util.ArrayList;

class Solution {

    public int minDecreasingSub(ArrayList<Integer> arr) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int x : arr) {

            int low = 0;
            int high = list.size();

            while (low < high) {

                int mid = low + (high - low) / 2;

                if (list.get(mid) > x) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            if (low == list.size()) {
                list.add(x);
            } else {
                list.set(low, x);
            }
        }

        return list.size();
    }
}

//Split into Sorted Subsequences
//Given an arr[] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.
//Input: arr[] = [3, 5, 1, 2]
//Output: 2
//Explanation: We can split the array into two subsequences. [3, 1], [5, 2] Both are strictly decreasing subsequence.

