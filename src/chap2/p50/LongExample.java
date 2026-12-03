package chap2.p50;

public class LongExample {
    public static void main(String[] args) {
        int[][] M = new int[2][3];

        for (int i = 0; i < M.length; i++) {
            for (int j = 0; j < M[i].length; j++) {
                System.out.println("M[" + i + "][" + j + "]=" + M[i][j]);
            }
        }

        M[1][0] = 80;
        M[1][2] = 99;

        for (int i = 0; i < M.length; i++) {
            for (int j = 0; j < M[i].length; j++) {
                System.out.println("M[" + i + "][" + j + "]=" + M[i][j]);
            }
        }
    }
}