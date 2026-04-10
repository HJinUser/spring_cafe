package com.coffee.constant;

// 상품의 카테고리 정보를 나타내기 위한 열거형 상수
// 한글 이름도 같이 명시합니다.

public enum Category { //여기서 enum으로 설정하면 파일이 enum이 되고 interface로 설정하면 interface가 된다.
    ALL("전체"), BREAD("빵"), BEVERAGE("음료수"), CAKE("케이크"), MACARON("마카롱");

    private String description ;

    Category(String description) {
        this.description = description ;
    }

    public String getDescription() {
        return description;
    }
}
