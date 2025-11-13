package ru.yandex.utils;

import java.util.Random;

public class RandomGenerator {
    public static long getRandomLong(long min, long max) {
        Random random = new Random();
        long range = max - min + 1;
        long randomInRange = Math.abs(random.nextLong()) % range;
        return min + randomInRange;
    }
}
