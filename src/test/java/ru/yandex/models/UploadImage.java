package ru.yandex.models;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.File;

@Data
@AllArgsConstructor
public class UploadImage {
    private Long petId;
    private String additionalMetadata;
    private File file;
}