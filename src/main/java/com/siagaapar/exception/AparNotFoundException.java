package com.siagaapar.exception;

public class AparNotFoundException extends RuntimeException {
    public AparNotFoundException(String code) {
        super("APAR dengan kode '" + code + "' tidak ditemukan");
    }

    public AparNotFoundException(Long id) {
        super("APAR dengan ID '" + id + "' tidak ditemukan");
    }
}
