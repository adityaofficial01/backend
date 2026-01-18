package com.aadiverse.app.admin.subcategory.enums;

public enum SubCategoryStatus {
    ACTIVE(1),
    DELETE(2),
    DEACTIVATE(3);

    private final int value;
     SubCategoryStatus(int values){
         this.value = values;
     }

     public int getValue(){
         return value;
     }
}
