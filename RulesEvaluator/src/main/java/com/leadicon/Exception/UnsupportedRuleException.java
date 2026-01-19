package com.leadicon.Exception;

public class UnsupportedRuleException extends RuntimeException{
    private String msg;
    public UnsupportedRuleException(String msg){
        super(msg);
    }
}
