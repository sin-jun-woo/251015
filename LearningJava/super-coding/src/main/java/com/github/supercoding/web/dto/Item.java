// 이 파일이 속한 패키지를 선언합니다. DTO(Data Transfer Object)들이 모여있는 경로입니다.
package com.github.supercoding.web.dto;

// 'ItemEntity' 클래스를 사용하기 위해 import 합니다. ItemEntity는 데이터베이스 테이블과 직접 매핑되는 객체일 가능성이 높습니다.
import com.github.supercoding.repository.ItemEntity;

// 'Objects' 클래스를 사용하기 위해 import 합니다. hashCode() 메소드에서 객체의 해시 코드를 생성할 때 사용됩니다.
import java.util.Objects;

// 'Item'이라는 이름의 public 클래스를 정의합니다.
// 이 클래스는 애플리케이션의 여러 계층(예: Controller, Service)에서 상품 정보를 전달하는 DTO(Data Transfer Object) 역할을 합니다.
public class Item {
    // 상품의 고유 식별자(ID)를 저장하는 private 문자열(String) 변수입니다.
    private String id;
    // 상품의 이름을 저장하는 private 문자열(String) 변수입니다.
    private String name;
    // 상품의 종류를 저장하는 private 문자열(String) 변수입니다.
    private String type;
    // 상품의 가격을 저장하는 private 정수(Integer) 변수입니다.
    private Integer price;
    // 상품의 상세 사양(cpu, capacity)을 담는 'Spec' 객체를 저장하는 private 변수입니다.
    private Spec spec;

    // 기본 생성자(No-argument constructor)입니다.
    // 매개변수 없이 'new Item()' 형태로 객체를 생성할 수 있게 합니다.
    public Item() {
    }

    // ID와 ItemBody 객체를 매개변수로 받는 생성자입니다.
    // 주로 새로운 상품을 생성할 때, 컨트롤러에서 받은 요청 본문(ItemBody)과 서비스에서 생성된 ID를 조합하여 Item 객체를 만들 때 사용됩니다.
    public Item(Integer id, ItemBody itemBody) {
        this.id = String.valueOf(id); // 정수형 id를 문자열로 변환하여 저장합니다.
        this.name = itemBody.getName();
        this.type = itemBody.getType();
        this.price = itemBody.getPrice();
        this.spec = itemBody.getSpec();
    }

    // 상품의 모든 속성을 개별적으로 받아 초기화하는 생성자입니다.
    // 테스트 코드나 다른 특정 상황에서 객체를 직접 생성할 때 유용합니다.
    public Item(String id, String name, String type, Integer price, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        // cpu와 capacity 정보를 사용하여 새로운 Spec 객체를 생성하고 할당합니다.
        this.spec = new Spec(cpu, capacity);
    }

    // 데이터베이스 엔티티 객체인 'ItemEntity'를 매개변수로 받는 생성자입니다.
    // 주로 Repository 계층에서 조회한 데이터(ItemEntity)를 서비스나 컨트롤러 계층에서 사용할 DTO(Item)로 변환할 때 사용됩니다.
    public Item(ItemEntity itemEntity) {
        this.id = String.valueOf(itemEntity.getId()); // 엔티티의 정수형 id를 문자열로 변환합니다.
        this.name = itemEntity.getName();
        this.type = itemEntity.getType();
        this.price = itemEntity.getPrice();
        // 엔티티의 cpu와 capacity 정보를 사용하여 새로운 Spec 객체를 생성합니다.
        this.spec = new Spec(itemEntity.getCpu(), itemEntity.getCapacity());
    }

    // 'id' 필드의 값을 반환하는 getter 메소드입니다.
    public String getId() {
        return id;
    }

    // 'name' 필드의 값을 반환하는 getter 메소드입니다.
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

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 Item 객체가 같은지 비교하는 로직을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 두 객체의 메모리 주소가 같으면, 동일한 객체이므로 true를 반환합니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상 객체(o)가 Item 클래스의 인스턴스가 아니면, 다른 타입의 객체이므로 false를 반환합니다.
        if (!(o instanceof Item)) {
            return false;
        }
        // 3. 비교 대상 객체를 Item 타입으로 형변환합니다.
        Item item = (Item) o;
        // 4. 두 객체의 'id' 필드 값이 같으면 동일한 객체로 간주하고 true를 반환합니다.
        return id.equals(item.id);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의하면 반드시 hashCode()도 재정의해야 합니다.
    // 이 메소드는 객체의 해시 코드를 반환하며, 주로 HashMap, HashSet 등에서 객체를 비교할 때 사용됩니다.
    @Override
    public int hashCode() {
        // 'id' 필드를 기준으로 해시 코드를 생성하여 반환합니다.
        // equals()에서 id를 기준으로 비교했으므로, hashCode()도 id를 기준으로 생성해야 일관성이 유지됩니다.
        return Objects.hashCode(id);
    }
}
