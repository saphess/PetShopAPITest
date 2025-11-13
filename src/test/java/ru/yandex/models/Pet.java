package ru.yandex.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Pet {
    private long id;
    private Category category;
    private String name;
    private List<String> photoUrls;
    private List<Tags> tags;
    private String status;

    @Data
    @Builder
    public static class Category {
        private long id;
        private String name;
    }

    @Data
    @Builder
    public static class Tags {
        private long id;
        private String name;
    }
}
