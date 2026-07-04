package com.siagaapar.exception;

public class InvalidInspectionException extends RuntimeException {
    public InvalidInspectionException(String message) {
        super("Inspeksi tidak valid: " + message);
    }
}
