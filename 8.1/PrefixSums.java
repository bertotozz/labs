public class PrefixSums {

  private final long[] prefix;

  public PrefixSums(int[] nums) {
    prefix = new long[nums.length + 1];
    for (int i = 0; i < nums.length; i++) {
      prefix[i + 1] = prefix[i] + nums[i];
    }
  }

  public long sum(int from, int to) {
    return prefix[to + 1] - prefix[from];
  }
}
