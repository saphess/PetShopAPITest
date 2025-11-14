package ru.yandex.utils;

import java.util.function.Supplier;

public class RetryRequest {
    static int maxAttempts = 10;

    public static <T> T retryRequest(Supplier<T> request) throws InterruptedException {
        for (int i = 0; i < maxAttempts; i++) {
            try {
                return request.get();
            } catch (AssertionError e) {
                if (i == maxAttempts - 1) throw e;
                Thread.sleep(2000);
            }
        }
        throw new AssertionError();
    }
}
