package ru.yandex.utils;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import static ru.yandex.utils.RandomGenerator.getRandomLong;

public class DataGenerator {
    static final Random random = new Random();
    public static long getRandomId() {
        long min = 100_000L;;
        long max = 999_999L;
        return getRandomLong(min, max);
    }

    public static String getRandomPetStatus() {
        String[] statuses = {"available", "pending", "sold"};
        return statuses[random.nextInt(statuses.length)];
    }

    public static String getRandomOrderStatus() {
        String[] statuses = {"placed", "approved", "delivered"};
        return statuses[random.nextInt(statuses.length)];
    }

    public static String getRandomCategoryName() {
        String[] names = {"dog", "cat", "fish", "hamster", "rat", "guinea pig", "parrot", "lizard"};
        return names[random.nextInt(names.length)];
    }

    public static String getFutureShipDate() {
        return ZonedDateTime.now()
                .plusDays(3)
                .format(DateTimeFormatter.ISO_INSTANT);
    }
}
