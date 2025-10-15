// 이 파일이 속한 패키지를 선언합니다. DTO(Data Transfer Object)들이 모여있는 경로입니다.
package com.github.supercoding.web.dto;

// 'Spec'이라는 이름의 public 클래스를 정의합니다.
// 이 클래스는 주로 데이터 전송 객체(DTO)로 사용되며, 상품의 상세 사양(cpu, capacity) 정보를 담는 역할을 합니다.
public class Spec {
    // 'cpu' 정보를 저장하기 위한 private 문자열(String) 변수입니다.
    // private으로 선언되어 클래스 외부에서 직접 접근할 수 없습니다.
    private String cpu;
    // 'capacity'(용량) 정보를 저장하기 위한 private 문자열(String) 변수입니다.
    private String capacity;

    // 기본 생성자(No-argument constructor)입니다.
    // 매개변수가 없는 생성자로, new Spec() 형태로 객체를 생성할 수 있게 합니다.
    // JSON 라이브러리(예: Jackson)가 JSON 데이터를 객체로 변환할 때 내부적으로 사용하기도 합니다.
    public Spec() {
    }

    // 모든 필드를 매개변수로 받는 생성자입니다.
    // 객체를 생성함과 동시에 'cpu'와 'capacity' 값을 초기화할 때 사용됩니다.
    public Spec(String cpu, String capacity) {
        this.cpu = cpu;
        this.capacity = capacity;
    }

    // 'cpu' 필드의 값을 반환하는 getter 메소드입니다.
    // 필드가 private이므로, 이 메소드를 통해서만 외부에서 cpu 값을 읽을 수 있습니다.
    public String getCpu() {
        return cpu;
    }

    // 'capacity' 필드의 값을 반환하는 getter 메소드입니다.
    // 이 메소드를 통해서만 외부에서 capacity 값을 읽을 수 있습니다.
    public String getCapacity() {
        return capacity;
    }
}
