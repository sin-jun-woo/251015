// 이 파일이 속한 패키지를 선언합니다. Repository 관련 클래스들이 모여있는 경로입니다.
package com.github.supercoding.repository;

// 'java.util.List' 인터페이스를 import 합니다.
import java.util.List;

// 'ElectronicStoreLtemRepository'라는 이름의 public 인터페이스를 정의합니다. (Ltem은 Item의 오타로 보입니다.)
// 이 인터페이스는 전자 상점의 상품(Item) 데이터에 접근하는 데 필요한 기능(메소드)들을 명세합니다.
// 실제 데이터 처리 로직은 이 인터페이스를 구현(implements)하는 클래스에서 작성됩니다.
// 이를 통해 데이터베이스 로직과 비즈니스 로직의 결합도를 낮출 수 있습니다.
public interface ElectronicStoreLtemRepository {

    // 모든 아이템 엔티티(ItemEntity)를 조회하는 메소드를 정의합니다.
    // 반환 타입은 ItemEntity 객체들을 담고 있는 List입니다.
    List<ItemEntity> findAllItems();

    // 새로운 아이템 엔티티(ItemEntity)를 저장하는 메소드를 정의합니다.
    // 매개변수로 저장할 ItemEntity 객체를 받으며, 저장 후 생성된 아이템의 ID(정수형)를 반환합니다.
    Integer saveItem(ItemEntity itemEntity);

    // 특정 ID를 가진 아이템 엔티티를 업데이트하는 메소드를 정의합니다.
    // 매개변수로 업데이트할 아이템의 ID와 새로운 데이터를 담은 ItemEntity 객체를 받습니다.
    // 업데이트된 후의 ItemEntity 객체를 반환합니다.
    ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity);

    // 특정 ID를 가진 아이템을 삭제하는 메소드를 정의합니다.
    // 매개변수로 삭제할 아이템의 ID(정수형)를 받습니다. 반환 값은 없습니다(void).
    void deleteItem(int parseInt);

    // 특정 ID를 가진 아이템 엔티티 하나를 조회하는 메소드를 정의합니다.
    // 매개변수로 조회할 아이템의 ID(정수형)를 받으며, 찾아낸 ItemEntity 객체를 반환합니다.
    ItemEntity findItemById(Integer idInt);
}
