// 이 파일이 속한 패키지를 선언합니다. DTO(Data Transfer Object)들이 모여있는 경로입니다.
package com.github.supercoding.web.dto;

// 'ItemBody'라는 이름의 public 클래스를 정의합니다.
// 이 클래스는 주로 클라이언트로부터 HTTP 요청의 본문(body)에 담겨 오는 상품 데이터를 받기 위한 DTO(Data Transfer Object)로 사용됩니다.
public class ItemBody {

    // 상품의 '이름'을 저장하기 위한 private 문자열(String) 변수입니다.
    private String name;
    // 상품의 '종류'(예: Smartphone, Laptop)를 저장하기 위한 private 문자열(String) 변수입니다.
    private String type;
    // 상품의 '가격'을 저장하기 위한 private 정수(Integer) 변수입니다.
    // int 대신 Integer 래퍼 클래스를 사용하여 null 값을 허용할 수 있습니다.
    private Integer price;
    // 상품의 상세 '사양'(cpu, capacity)을 담는 'Spec' 객체를 저장하기 위한 private 변수입니다.
    // 이처럼 다른 DTO를 멤버 변수로 가질 수 있습니다.
    private Spec spec;

    // 기본 생성자(No-argument constructor)입니다.
    // 매개변수가 없는 생성자로, new ItemBody() 형태로 객체를 생성할 수 있게 합니다.
    // Spring MVC가 JSON 요청 본문을 이 객체로 변환할 때 내부적으로 이 생성자를 사용합니다.
    public ItemBody() {
    }

    // 'name' 필드의 값을 반환하는 getter 메소드입니다.
    // 필드가 private이므로, 이 메소드를 통해서만 외부에서 name 값을 읽을 수 있습니다.
    public String getName() {
        return name;
    }

    // 'type' 필드의 값을 반환하는 getter 메소드입니다.
    public String getType() {
        return type;
    }

    // 'price' 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getPrice() {
        return price;
    }

    // 'spec' 필드의 값을 반환하는 getter 메소드입니다.
    public Spec getSpec() {
        return spec;
    }
}
