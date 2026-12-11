public class Roguelike {

  private final int[][] field;
  private final int[][] best;

  public Roguelike(int[][] field) {
    this.field = field;
    this.best = new int[field.length][field[0].length];
    fillBest();
  }

  public int getMaxSum() {
    return best[field.length - 1][field[0].length - 1];
  }

  public String getPath() {
    StringBuilder path = new StringBuilder();
    int row = field.length - 1;
    int column = field[0].length - 1;
    while (row > 0 || column > 0) {
      if (row == 0 || (column > 0 && best[row][column - 1] >= best[row - 1][column])) {
        path.append('R');
        column--;
      } else {
        path.append('D');
        row--;
      }
    }
    return path.reverse().toString();
  }

  private void fillBest() {
    for (int row = 0; row < field.length; row++) {
      for (int column = 0; column < field[0].length; column++) {
        best[row][column] = field[row][column] + findBestBefore(row, column);
      }
    }
  }

  private int findBestBefore(int row, int column) {
    if (row == 0 && column == 0) {
      return 0;
    }
    if (row == 0) {
      return best[row][column - 1];
    }
    if (column == 0) {
      return best[row - 1][column];
    }
    return Math.max(best[row - 1][column], best[row][column - 1]);
  }
}
