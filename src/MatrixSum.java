public class MatrixSum {
    public static void main(String[] args) {

        int[][] mt1 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int[][] mt2 = {
                {6, 8, 9},
                {4, 7, 10}
        };

        int[][] result = {
                {0, 0, 0},
                {0, 0, 0}
        };

        for (int i = 0; i < mt1.length; i++) {
            for (int j = 0; j < mt1[i].length; j++) {

                result[i][j] = mt1[i][j] + mt2[i][j];

                System.out.print(result[i][j] + " ");
            }

            System.out.println();
        }
    }
}