package com.aadiverse.app.admin.faq.enums;

public enum FaqStatus {
    ACTIVE(1),
    DELETE(2),
    DEACTIVATE(3);

    private final int value;
    FaqStatus(int values){
        this.value = values;
    }

    public int getValue(){
        return value;
    }
}
