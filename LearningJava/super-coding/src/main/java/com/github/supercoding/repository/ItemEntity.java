// 이 파일이 속한 패키지를 선언합니다. Repository 관련 클래스들이 모여있는 경로입니다.
package com.github.supercoding.repository;

// 'ItemEntity'라는 이름의 public 클래스를 정의합니다.
// 이 클래스는 데이터베이스의 'item' 테이블과 직접적으로 매핑되는 객체(Entity)입니다.
// 테이블의 각 컬럼(column)은 이 클래스의 필드(field)에 해당합니다.
public class ItemEntity {
    // 상품의 고유 ID를 저장하는 private 정수(Integer) 변수입니다. 데이터베이스의 기본 키(Primary Key)에 해당합니다.
    private Integer id;
    // 상품의 이름을 저장하는 private 문자열(String) 변수입니다.
    private String name;
    // 상품의 종류를 저장하는 private 문자열(String) 변수입니다.
    private String type;
    // 상품의 가격을 저장하는 private 정수(Integer) 변수입니다.
    private Integer price;
    // 상품의 CPU 정보를 저장하는 private 문자열(String) 변수입니다.
    private String cpu;
    // 상품의 용량 정보를 저장하는 private 문자열(String) 변수입니다.
    private String capacity;

    // 모든 필드를 매개변수로 받는 생성자입니다.
    // 데이터베이스에서 조회한 데이터를 객체로 만들거나, 데이터베이스에 저장할 객체를 생성할 때 사용됩니다.
    public ItemEntity(Integer id, String name, String type, Integer price, String cpu, String capacity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.cpu = cpu;
        this.capacity = capacity;
    }

    // 'id' 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getId() {
        return id;
    }

    // 'id' 필드의 값을 설정하는 setter 메소드입니다.
    public void setId(Integer id) {
        this.id = id;
    }

    // 'name' 필드의 값을 반환하는 getter 메소드입니다.
    public String getName() {
        return name;
    }

    // 'name' 필드의 값을 설정하는 setter 메소드입니다.
    public void setName(String name) {
        this.name = name;
    }

    // 'type' 필드의 값을 반환하는 getter 메소드입니다.
    public String getType() {
        return type;
    }

    // 'type' 필드의 값을 설정하는 setter 메소드입니다.
    public void setType(String type) {
        this.type = type;
    }

    // 'price' 필드의 값을 반환하는 getter 메소드입니다.
    public Integer getPrice() {
        return price;
    }

    // 'price' 필드의 값을 설정하는 setter 메소드입니다.
    public void setPrice(Integer price) {
        this.price = price;
    }

    // 'cpu' 필드의 값을 반환하는 getter 메소드입니다.
    public String getCpu() {
        return cpu;
    }

    // 'cpu' 필드의 값을 설정하는 setter 메소드입니다.
    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    // 'capacity' 필드의 값을 반환하는 getter 메소드입니다.
    public String getCapacity() {
        return capacity;
    }

    // 'capacity' 필드의 값을 설정하는 setter 메소드입니다.
    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    // Object 클래스의 equals() 메소드를 오버라이드(재정의)합니다.
    // 두 ItemEntity 객체가 같은지 비교하는 로직을 정의합니다.
    @Override
    public boolean equals(Object o) {
        // 1. 비교하는 두 객체의 메모리 주소가 같으면, 동일한 객체이므로 true를 반환합니다.
        if (this == o) {
            return true;
        }
        // 2. 비교 대상 객체(o)가 ItemEntity 클래스의 인스턴스가 아니면, 다른 타입의 객체이므로 false를 반환합니다.
        if (!(o instanceof ItemEntity)) {
            return false;
        }

        // 3. 비교 대상 객체를 ItemEntity 타입으로 형변환합니다.
        ItemEntity that = (ItemEntity) o;

        // 4. 두 객체의 'id' 필드 값이 같으면 동일한 객체로 간주하고 true를 반환합니다.
        return id.equals(that.id);
    }

    // Object 클래스의 hashCode() 메소드를 오버라이드(재정의)합니다.
    // equals()를 재정의하면 반드시 hashCode()도 재정의해야 합니다.
    // 이 메소드는 객체의 해시 코드를 반환하며, 주로 HashMap, HashSet 등에서 객체를 비교할 때 사용됩니다.
    @Override
    public int hashCode() {
        // 'id' 필드를 기준으로 해시 코드를 생성하여 반환합니다.
        // equals()에서 id를 기준으로 비교했으므로, hashCode()도 id를 기준으로 생성해야 일관성이 유지됩니다.
        return id.hashCode();
    }
}
