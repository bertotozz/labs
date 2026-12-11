public class LongestCommon {

  public int findLength(String first, String second) {
    int[][] length = new int[first.length() + 1][second.length() + 1];
    for (int i = 1; i <= first.length(); i++) {
      for (int j = 1; j <= second.length(); j++) {
        if (first.charAt(i - 1) == second.charAt(j - 1)) {
          length[i][j] = length[i - 1][j - 1] + 1;
        } else {
          length[i][j] = Math.max(length[i - 1][j], length[i][j - 1]);
        }
      }
    }
    return length[first.length()][second.length()];
  }
}
