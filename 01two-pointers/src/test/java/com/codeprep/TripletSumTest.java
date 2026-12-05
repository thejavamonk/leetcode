package com.codeprep;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TripletSumTest {

    @Test
    void findsUniqueTripletsThatSumToZero() {
        ArrayList<Integer> nums = new ArrayList<>(List.of(0, -1, 2, -3, 1));

        ArrayList<ArrayList<Integer>> result = TripletSum.triplet_sum(nums);

        assertEquals(
                List.of(List.of(-3, 1, 2), List.of(-1, 0, 1)),
                result
        );
    }

    @Test
    void skipsDuplicateTriplets() {
        ArrayList<Integer> nums = new ArrayList<>(List.of(-1, 0, 1, 2, -1, -4));

        ArrayList<ArrayList<Integer>> result = TripletSum.triplet_sum(nums);

        assertEquals(
                List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
                result
        );
    }

    @Test
    void returnsEmptyWhenNoTripletSumsToZero() {
        ArrayList<Integer> nums = new ArrayList<>(List.of(1, 2, -2, -1));

        assertEquals(List.of(), TripletSum.triplet_sum(nums));
    }
}
