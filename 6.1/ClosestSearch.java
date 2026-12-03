public class ClosestSearch {

  public int findClosest(int[] sorted, int target) {
    int left = 0;
    int right = sorted.length - 1;
    while (left < right) {
      int middle = (left + right) / 2;
      if (sorted[middle] < target) {
        left = middle + 1;
      } else {
        right = middle;
      }
    }
    if (left > 0 && target - sorted[left - 1] <= Math.abs(sorted[left] - target)) {
      return sorted[left - 1];
    }
    return sorted[left];
  }
}
