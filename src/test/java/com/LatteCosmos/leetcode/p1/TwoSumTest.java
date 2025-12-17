package com.LatteCosmos.leetcode.p1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {

    @Test
    void example1() {
        com.LatteCosmos.leetcode.p1.TwoSum s = new com.LatteCosmos.leetcode.p1.TwoSum();
        assertArrayEquals(new int[]{0, 1}, s.twoSum(new int[]{2,7,11,15}, 9));
    }

    @Test
    void handlesDuplicates() {
        com.LatteCosmos.leetcode.p1.TwoSum s = new com.LatteCosmos.leetcode.p1.TwoSum();
        int[] ans = s.twoSum(new int[]{3,3}, 6);
        assertArrayEquals(new int[]{0, 1}, ans);
    }
}
