package LeetcodeBinaryProblems;

public class PeakElement2I {
    public static void main(String[] args) {
        class Solution {
            public int[] findPeakGrid(int[][] mat) {
                int row = mat.length;
                int col = mat[0].length;

                int start = 0;
                int end = col - 1;

                while (start <= end) {
                    int mid = start + (end - start) / 2;
                    int maxRow = findMax(mat, mid);

                    int left = (mid - 1 >= 0) ? mat[maxRow][mid - 1] : -1;
                    int right = (mid + 1 < col) ? mat[maxRow][mid + 1] : -1;

                    if (mat[maxRow][mid] > left && mat[maxRow][mid] > right) {
                        return new int[]{maxRow, mid};
                    } else if (mat[maxRow][mid] < left) {
                        end = mid - 1;
                    } else {
                        start = mid + 1;
                    }

                }
                return new int[]{-1, -1};


            }

            public int findMax(int[][] mat, int col) {
                int maxRow = 0;
                for (int r = 0; r < mat.length; r++) {
                    if (mat[r][col] > mat[maxRow][col]) {
                        maxRow = r;
                    }
                }
                return maxRow;
            }
        }
    }
}
