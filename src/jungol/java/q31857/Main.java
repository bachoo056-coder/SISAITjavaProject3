package jungol.java.q31857;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 입력값 담아두는 배열
        int[][] arr = new int[3][3];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // 세로열 합계 담아두는 배열
        int[] columnSumArr = new int[3];

        // 입력값 출력 및 합계
        for (int i = 0; i < arr.length; i++) {
            int rowSum = 0; // 현재 row 값
            int columnSum = 0; // 현재 column 값

            // 현재 i가 0일 때
            // row[0][0] --> row[0][1] --> row[0][2] --> row[0][3]
            for (int j = 0; j < arr[i].length; j++) {
                int currentScore = arr[i][j];
                System.out.print(currentScore + " ");

                // 현재 i가 0일 때
                // row[0][0] --> row[0][1] --> row[0][2] --> row[0][3] 합
                rowSum += currentScore;

                // 현재 i가 0일 때
                // row[0][0] --> row[1][0] --> row[2][0] --> row[3][0] 합
                columnSum += arr[j][i];
            }
            columnSumArr[i] = columnSum;
            System.out.println(rowSum);
        }

        // columnSum 출력 및 합계
        int sum = 0;
        for (int i = 0; i < columnSumArr.length; i++) {
            int currentColumnSum = columnSumArr[i];
            System.out.print(currentColumnSum + " ");
            sum += currentColumnSum;
        }
        System.out.println(sum);
    }
}