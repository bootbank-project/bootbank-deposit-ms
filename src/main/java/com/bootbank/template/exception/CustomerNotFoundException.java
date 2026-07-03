package com.bootbank.template.exception;

public class CustomerNotFoundException extends RuntimeException {

    public CustomerNotFoundException(String cif) {
        super("CIF koduna sahib müştəri sistemdə mövcud deyil: " + cif);
    }
}