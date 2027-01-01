package com.wu;

import java.util.List;
import org.junit.Test;

/**
 *
 * @author flaqu
 */
public class DispersedSamplerImprovedTest {

    @Test
    public void generateTest() {
        int[] favorites = {17, 7,
            9,
            5,
            20
        };

        for (int i = 1; i <= 4; i++) {
            List<Integer> set = DispersedSamplerImproved.generate(1, 80, 5, favorites, 0.25);
            System.out.println("Set " + i + ": " + set);
        }
    }
}
