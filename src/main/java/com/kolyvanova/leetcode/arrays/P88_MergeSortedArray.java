package com.kolyvanova.leetcode.arrays;

import java.util.Arrays;

/**
 * Входные данные: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 * Выходные данные: [1,2,2,3,5,6]
 * Пояснение: Объединяемые массивы: [1,2,3] и [2,5,6].
 * Результат объединения: [1,2,2,3,5,6] с подчеркнутыми элементами из nums1.
 */

public class P88_MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1; // указатель для nums1
        int j = n - 1; // указатель для nums2
        int k = m + n - 1; // указатель на результат

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j])
                nums1[k--] = nums1[i--];
            else
                nums1[k--] = nums2[j--];
        }
    }
}
