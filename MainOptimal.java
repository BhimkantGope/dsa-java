import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class MainOptimal {
    public static void main(String[] args) {
        int[] a = {1, 5, 1, 1, 6, 4};
        new Solution().wiggleSort(a);
        System.out.println(Arrays.toString(a));   // any valid answer, e.g. [1, 5, 1, 6, 1, 4]

        int[] b = {1, 3, 2, 2, 3, 1};
        new Solution().wiggleSort(b);
        System.out.println(Arrays.toString(b));   // any valid answer
    }
}

// ---------- Optimized: expected O(n) time, O(1) extra space ----------
class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        if (n < 2) return;

        // Step 1: find the median (element at sorted index n/2) without sorting
        int median = kthSmallest(nums, n / 2);

        // Step 2: 3-way partition (Dutch National Flag) on "virtual" indexes
        //   bigger than median  -> front of virtual order (odd positions)
        //   equal to median     -> middle
        //   smaller than median -> end of virtual order (even positions)
        int left = 0, current = 0, right = n - 1;
        while (current <= right) {
            int mapped = virtualIndex(current, n);

            if (nums[mapped] > median) {
                swap(nums, virtualIndex(left, n), mapped);
                left++;
                current++;
            } else if (nums[mapped] < median) {
                swap(nums, mapped, virtualIndex(right, n));
                right--;                       // do not move current: the swapped-in value is unchecked
            } else {
                current++;
            }
        }
    }

    // Virtual order of real positions: odd positions first (1, 3, 5, ...), then even (0, 2, 4, ...)
    private int virtualIndex(int i, int n) {
        return (1 + 2 * i) % (n | 1);
    }

    // Quickselect: k-th smallest value (0-based) without fully sorting
    private int kthSmallest(int[] a, int k) {
        int low = 0, high = a.length - 1;

        while (low <= high) {
            int pivot = a[ThreadLocalRandom.current().nextInt(low, high + 1)];

            // 3-way partition of a[low..high] around pivot: [ < pivot | == pivot | > pivot ]
            int lt = low, i = low, gt = high;
            while (i <= gt) {
                if (a[i] < pivot) {
                    swap(a, lt++, i++);
                } else if (a[i] > pivot) {
                    swap(a, i, gt--);
                } else {
                    i++;
                }
            }

            if (k < lt) high = lt - 1;          // k-th smallest is in the "< pivot" part
            else if (k > gt) low = gt + 1;      // it is in the "> pivot" part
            else return pivot;                  // it is the pivot itself
        }
        throw new AssertionError("k-th element not found");
    }

    private void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}