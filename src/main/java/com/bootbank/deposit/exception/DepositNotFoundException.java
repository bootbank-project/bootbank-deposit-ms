package com.bootbank.deposit.exception;

public class DepositNotFoundException extends RuntimeException{
    public DepositNotFoundException(String msg){
        super(msg);
    }
}
