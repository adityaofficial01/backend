package com.aadiverse.app.admin.category.enums;

public enum CategoryStatus {
    ACTIVE(1),
    DELETED(2),
    DEACTIVATED(3);

    private final int value;
    CategoryStatus(int value){
        this.value = value;
    }

    public int getValue(){
        return value;
    }

}
