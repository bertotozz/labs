import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LongestIncreasing {

  private static final int NO_PREVIOUS = -1;

  public List<Integer> find(int[] nums) {
    int[] length = new int[nums.length];
    int[] previous = new int[nums.length];
    int bestEnd = 0;
    for (int i = 0; i < nums.length; i++) {
      length[i] = 1;
      previous[i] = NO_PREVIOUS;
      for (int j = 0; j < i; j++) {
        if (nums[j] < nums[i] && length[j] + 1 > length[i]) {
          length[i] = length[j] + 1;
          previous[i] = j;
        }
      }
      if (length[i] > length[bestEnd]) {
        bestEnd = i;
      }
    }
    return restore(nums, previous, bestEnd);
  }

  private List<Integer> restore(int[] nums, int[] previous, int end) {
    List<Integer> result = new ArrayList<>();
    for (int i = end; i != NO_PREVIOUS; i = previous[i]) {
      result.add(nums[i]);
    }
    Collections.reverse(result);
    return result;
  }
}
