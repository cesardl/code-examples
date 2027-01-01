package com.wu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 *
 * @author Cesar.Diaz
 */
public class DispersedSamplerImproved {

    private static final Random sharedRandom = new Random();

    /**
     * Generates a sorted list of unique random integers using stratified sampling,
     * giving preference to in-range favorite numbers within their respective segments.
     *
     * @param min            Minimum value (inclusive).
     * @param max            Maximum value (inclusive).
     * @param count          Number of unique numbers to return.
     * @param favorites      Array of favorite numbers to favor when they fall in a segment.
     * @param favoriteChance Probability (0.0 to 1.0) of picking an eligible favorite in a segment.
     * @return Sorted list of {@code count} unique integers.
     */
    public static List<Integer> generate(
            int min,
            int max,
            int count,
            int[] favorites,
            double favoriteChance
    ) {
        if (min > max) {
            throw new IllegalArgumentException("min cannot be greater than max.");
        }
        if (count <= 0) {
            throw new IllegalArgumentException("count must be greater than zero.");
        }
        if (favoriteChance < 0.0 || favoriteChance > 1.0) {
            throw new IllegalArgumentException("favoriteChance must be between 0.0 and 1.0.");
        }

        long totalRangeSize = (long) max - min + 1;
        if (totalRangeSize < count) {
            throw new IllegalArgumentException(
                "Range does not contain enough unique numbers for count=" + count + "."
            );
        }

        Set<Integer> favoritePool = new HashSet<>();
        if (favorites != null) {
            for (int fav : favorites) {
                if (fav >= min && fav <= max) {
                    favoritePool.add(fav);
                }
            }
        }

        Set<Integer> selected = new HashSet<>(count);
        int segmentLength = (int) (totalRangeSize / count);
        int remainder = (int) (totalRangeSize % count);
        int currentMin = min;

        for (int i = 0; i < count; i++) {
            int segmentStart = currentMin;
            int segmentEnd = currentMin + segmentLength - 1;

            if (i < remainder) {
                segmentEnd++;
            }
            if (i == count - 1) {
                segmentEnd = max;
            }

            List<Integer> segmentFavorites = new ArrayList<>();
            for (int fav : favoritePool) {
                if (fav >= segmentStart && fav <= segmentEnd && !selected.contains(fav)) {
                    segmentFavorites.add(fav);
                }
            }

            int chosen;
            if (!segmentFavorites.isEmpty() && sharedRandom.nextDouble() < favoriteChance) {
                chosen = segmentFavorites.get(sharedRandom.nextInt(segmentFavorites.size()));
            } else {
                int segmentRange = segmentEnd - segmentStart + 1;
                do {
                    chosen = segmentStart + sharedRandom.nextInt(segmentRange);
                } while (selected.contains(chosen));
            }

            selected.add(chosen);
            currentMin = segmentEnd + 1;
        }

        List<Integer> result = new ArrayList<>(selected);
        Collections.sort(result);
        return result;
    }
}
