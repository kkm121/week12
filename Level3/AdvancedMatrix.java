public class AdvancedMatrix {
    public static void main(String[] args) {
        int[][] matrix2x2 = {
            {4, 3},
            {3, 2}
        };
        
        System.out.println("2x2 Matrix Inverse:");
        double det2x2 = (matrix2x2[0][0] * matrix2x2[1][1]) - (matrix2x2[0][1] * matrix2x2[1][0]);
        if (det2x2 == 0) {
            System.out.println("Inverse does not exist.");
        } else {
            double[][] inv2x2 = new double[2][2];
            inv2x2[0][0] = matrix2x2[1][1] / det2x2;
            inv2x2[0][1] = -matrix2x2[0][1] / det2x2;
            inv2x2[1][0] = -matrix2x2[1][0] / det2x2;
            inv2x2[1][1] = matrix2x2[0][0] / det2x2;
            
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inv2x2[i][j] + " ");
                }
                System.out.println();
            }
        }
        
        int[][] matrix3x3 = {
            {1, 2, 3},
            {0, 1, 4},
            {5, 6, 0}
        };
        
        System.out.println("\n3x3 Matrix Determinant:");
        int det3x3 = 0;
        det3x3 += matrix3x3[0][0] * (matrix3x3[1][1] * matrix3x3[2][2] - matrix3x3[1][2] * matrix3x3[2][1]);
        det3x3 -= matrix3x3[0][1] * (matrix3x3[1][0] * matrix3x3[2][2] - matrix3x3[1][2] * matrix3x3[2][0]);
        det3x3 += matrix3x3[0][2] * (matrix3x3[1][0] * matrix3x3[2][1] - matrix3x3[1][1] * matrix3x3[2][0]);
        System.out.println(det3x3);
    }
}
