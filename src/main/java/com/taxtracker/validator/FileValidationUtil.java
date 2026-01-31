package com.taxtracker.validator;

import com.taxtracker.exception.CustomException;

public class FileValidationUtil {

    private FileValidationUtil() {}

    public static void validate(
            String fileName,
            String fileType,
            Long fileSize
    ) {
        if (fileName == null || fileName.isBlank()) {
            throw new CustomException("document.filename.required");
        }

        if (fileType == null || fileType.isBlank()) {
            throw new CustomException("document.filetype.required");
        }

        if (fileSize == null || fileSize <= 0) {
            throw new CustomException("document.filesize.invalid");
        }

        if (fileSize > 5 * 1024 * 1024) {
            throw new CustomException("document.filesize.exceeded");
        }
    }
}