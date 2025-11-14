package ru.yandex.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Order {
    private long id;
    private long petId;
    private int quantity;
    private String shipDate;
    private String status;
    private Boolean complete;
}
