public class SegmentTree {

  private final int size;
  private final int[] tree;

  public SegmentTree(int[] nums) {
    size = nums.length;
    tree = new int[2 * size];
    for (int i = 0; i < size; i++) {
      tree[size + i] = nums[i];
    }
    for (int i = size - 1; i > 0; i--) {
      tree[i] = Math.min(tree[2 * i], tree[2 * i + 1]);
    }
  }

  public int min(int from, int toExclusive) {
    int left = from + size;
    int right = toExclusive + size;
    int result = Integer.MAX_VALUE;
    while (left < right) {
      if (left % 2 == 1) {
        result = Math.min(result, tree[left]);
        left++;
      }
      if (right % 2 == 1) {
        right--;
        result = Math.min(result, tree[right]);
      }
      left /= 2;
      right /= 2;
    }
    return result;
  }
}
