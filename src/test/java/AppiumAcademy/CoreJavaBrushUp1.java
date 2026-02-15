package AppiumAcademy;

public class CoreJavaBrushUp1 {

	public record MaxValueColumnSummary(int maxValue, int maxRow, int maxColumn, int minValueInMaxColumn) {
	}

	public static MaxValueColumnSummary getMaxValueAndColumnMin(int[][] matrix) {
		if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
			throw new IllegalArgumentException("Matrix must be non-empty");
		}

		int columnCount = matrix[0].length;
		for (int[] row : matrix) {
			if (row == null || row.length != columnCount) {
				throw new IllegalArgumentException("Matrix must be rectangular and contain no null rows");
			}
		}

		int maxValue = matrix[0][0];
		int maxRow = 0;
		int maxColumn = 0;

		for (int row = 0; row < matrix.length; row++) {
			for (int column = 0; column < matrix[row].length; column++) {
				if (matrix[row][column] > maxValue) {
					maxValue = matrix[row][column];
					maxRow = row;
					maxColumn = column;
				}
			}
		}

		int minValueInMaxColumn = matrix[0][maxColumn];
		for (int row = 1; row < matrix.length; row++) {
			if (matrix[row][maxColumn] < minValueInMaxColumn) {
				minValueInMaxColumn = matrix[row][maxColumn];
			}
		}

		return new MaxValueColumnSummary(maxValue, maxRow, maxColumn, minValueInMaxColumn);
	}

	public static void main(String[] args) {
		int myNum = 5;
		String myName = "mohamed";
		char letter = 'a';
		double dec = 5.99;
		boolean myCard = true;

		System.out.println("my name is " + myName);

		int[] arr = new int[4];

		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 5;

		int[] arr2 = {1, 4, 6, 9, 12};

		System.out.println(arr[3]);
		System.out.println(arr2[3]);

		for (int i = 0; i < arr2.length; i++) {
			System.out.println(arr2[i]);
		}

		String[] name = {"mohamed", "ahmed", "mostafa"};

		for (int i = 0; i < name.length; i++) {
			System.out.println(name[i]);
		}

		for (String s : name) {
			System.out.println(s);
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(i);
			}
		}

		int[][] matrix = {
				{2, 6, 4},
				{8, 5, 7},
				{1, 9, 3}
		};

		MaxValueColumnSummary summary = getMaxValueAndColumnMin(matrix);
		System.out.println("Max value: " + summary.maxValue());
		System.out.println("Row of max value: " + summary.maxRow());
		System.out.println("Min value in max column: " + summary.minValueInMaxColumn());
	}
}
