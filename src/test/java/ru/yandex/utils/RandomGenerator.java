package ru.yandex.utils;

import java.util.Random;

public class RandomGenerator {
    private static Random random = new Random();

    public static long getRandomLong(long min, long max) {
        long range = max - min + 1;
        long randomInRange = Math.abs(random.nextLong()) % range;
        return min + randomInRange;
    }

    public static int getRandomInt(int min, int max) {
        int range = max - min + 1;
        int randomInRange = Math.abs(random.nextInt()) % range;
        return min + randomInRange;
    }
}
