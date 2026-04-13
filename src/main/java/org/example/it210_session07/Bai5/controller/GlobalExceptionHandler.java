package org.example.it210_session07.Bai5.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("errorMessage", "Banner upload thất bại: File quá lớn (Vượt quá giới hạn 10MB)!");
            return "Bai5/error-upload";
        }

        model.addAttribute("errorMessage", "Lỗi hệ thống: " + ex.getMessage());
        return "Bai5/error-upload";
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxSizeException(MaxUploadSizeExceededException ex, Model model) {
        model.addAttribute("errorMessage", "Banner upload thất bại: File tải lên vượt quá 10MB!");
        return "Bai5/error-upload";
    }
}