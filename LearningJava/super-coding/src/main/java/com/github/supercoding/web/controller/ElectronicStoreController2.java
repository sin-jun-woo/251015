// 이 파일이 속한 패키지를 선언합니다.
package com.github.supercoding.web.controller;

// 필요한 클래스들을 import 합니다.
import com.github.supercoding.repository.ElectronicStoreLtemRepository; // 오타가 있는 클래스명입니다. (Ltem -> Item)
import com.github.supercoding.repository.ItemEntity;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

// @RestController: 이 클래스가 RESTful 웹 서비스의 컨트롤러임을 나타냅니다.
// 이 어노테이션이 붙은 클래스의 메소드들은 기본적으로 HTTP Response Body에 직접 데이터를 작성하게 됩니다. (주로 JSON 형태)
@RestController
// @RequestMapping("/api"): 이 컨트롤러의 모든 메소드에 대한 공통 URL 경로를 '/api'로 지정합니다.
// 예를 들어, @GetMapping("/items")는 실제로는 '/api/items' 경로에 매핑됩니다.
@RequestMapping("/api")
public class ElectronicStoreController2 {

    // 'ElectronicStoreLtemRepository' 타입의 private 멤버 변수를 선언합니다.
    // 이 변수는 데이터베이스와 상호작용하는 로직을 담고 있는 Repository 객체를 저장하기 위해 사용됩니다.
    private ElectronicStoreLtemRepository electronicStoreItemRepository;

    // 생성자(Constructor)입니다. Spring의 의존성 주입(Dependency Injection)을 통해
    // 'ElectronicStoreLtemRepository'의 인스턴스를 외부에서 주입받습니다.
    public ElectronicStoreController2(ElectronicStoreLtemRepository electronicStoreItemRepository) {
        this.electronicStoreItemRepository = electronicStoreItemRepository;
    }

    // @PostMapping("/items"): HTTP POST 요청을 '/api/items' 경로로 매핑합니다. 주로 리소스를 생성할 때 사용됩니다.
    // @RequestBody ItemBody itemBody: HTTP 요청의 본문(body)에 있는 JSON 데이터를 'ItemBody' 객체로 변환하여 받습니다.
    public Integer registerItem(@RequestBody ItemBody itemBody) {
        // 요청 본문(itemBody)의 데이터를 사용하여 데이터베이스에 저장할 'ItemEntity' 객체를 생성합니다.
        // id는 데이터베이스에서 자동 생성되므로 null로 설정합니다.
        ItemEntity itemEntity = new ItemEntity(null, itemBody.getName(), itemBody.getType(),
                itemBody.getPrice(), itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());
        // Repository를 통해 ItemEntity를 데이터베이스에 저장하고, 생성된 ID를 반환받습니다.
        Integer id = electronicStoreItemRepository.saveItem(itemEntity);
        // 생성된 아이템의 ID를 클라이언트에게 반환합니다.
        return id;
    }

    // @GetMapping("/items"): HTTP GET 요청을 '/api/items' 경로로 매핑합니다. 주로 리소스 목록을 조회할 때 사용됩니다.
    public List<Item> getAllItems() {
        // Repository를 통해 모든 아이템 엔티티(ItemEntity) 목록을 데이터베이스에서 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreItemRepository.findAllItems();
        // 조회된 엔티티 목록(itemEntities)을 클라이언트에게 전달할 DTO(Item) 목록으로 변환합니다.
        // Java Stream API를 사용합니다.
        List<Item> items = itemEntities.stream()
                .map(Item::new) // 각 ItemEntity를 Item 객체로 변환합니다. (Item::new는 itemEntity -> new Item(itemEntity)와 동일)
                .collect(Collectors.toList()); // 변환된 Item 객체들을 새로운 List로 수집합니다.
        // 변환된 아이템 목록을 클라이언트에게 반환합니다.
        return items;
    }

    // @GetMapping("/items/{id}"): HTTP GET 요청을 '/api/items/{id}'와 같은 동적인 경로로 매핑합니다.
    // {id} 부분은 경로 변수(Path Variable)로, URL 경로의 일부가 값으로 사용됩니다.
    public Item getItemById(@PathVariable String id) {
        // 경로 변수로 받은 문자열 'id'를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // Repository를 통해 해당 ID를 가진 아이템 엔티티를 조회합니다.
        ItemEntity itemEntity = electronicStoreItemRepository.findItemById(idInt);
        // 조회된 엔티티를 DTO(Item) 객체로 변환합니다.
        Item item = new Item(itemEntity);
        // 변환된 아이템 객체를 클라이언트에게 반환합니다.
        return item;
    }

    // @GetMapping("/items-query"): HTTP GET 요청을 '/api/items-query' 경로로 매핑합니다.
    // @RequestParam("id") String id: URL의 쿼리 파라미터(?id=1)에서 'id' 값을 추출하여 문자열 'id' 변수에 할당합니다.
    public Item getItemByQueryId(@RequestParam("id") String id) {
        // 쿼리 파라미터로 받은 문자열 'id'를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.parseInt(id);
        // Repository를 통해 해당 ID를 가진 아이템 엔티티를 조회합니다.
        ItemEntity itemEntity = electronicStoreItemRepository.findItemById(idInt);
        // 조회된 엔티티를 DTO(Item) 객체로 변환합니다.
        Item item = new Item(itemEntity);
        // 변환된 아이템 객체를 클라이언트에게 반환합니다.
        return item;
    }

    // @GetMapping("/items-queries"): HTTP GET 요청을 '/api/items-queries' 경로로 매핑합니다.
    // @RequestParam("id") List<String> ids: 쿼리 파라미터로 여러 개의 'id' 값을 받습니다. (예: ?id=1&id=2&id=3)
    public List<Item> getItemByQueryId(@RequestParam("id") List<String> ids) {
        // 먼저 모든 아이템 엔티티를 데이터베이스에서 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreItemRepository.findAllItems();
        // 조회된 전체 아이템 목록을 스트림으로 변환한 후, 필터링과 매핑을 수행합니다.
        List<Item> items = itemEntities.stream()
                .map(Item::new) // 각 엔티티를 Item DTO로 변환합니다.
                .filter((item -> ids.contains(item.getId()))) // 쿼리 파라미터로 받은 id 목록(ids)에 포함된 아이템만 남깁니다.
                .collect(Collectors.toList()); // 필터링된 아이템들을 List로 수집합니다.
        // 필터링된 아이템 목록을 클라이언트에게 반환합니다.
        return items;
    }

    // @DeleteMapping("/items/{id}"): HTTP DELETE 요청을 '/api/items/{id}' 경로로 매핑합니다. 리소스를 삭제할 때 사용됩니다.
    public String deleteItemById(@PathVariable String id) {
        // 경로 변수로 받은 'id'를 정수로 변환하여 Repository의 삭제 메소드를 호출합니다.
        electronicStoreItemRepository.deleteItem(Integer.parseInt(id));
        // 삭제 성공 메시지를 문자열로 반환합니다.
        return "Object with id =" + id + "has been deleted";
    }

    // @PutMapping("/items/{id}"): HTTP PUT 요청을 '/api/items/{id}' 경로로 매핑합니다. 리소스를 전체 업데이트할 때 사용됩니다.
    public Item updateItem(@PathVariable String id, @RequestBody ItemBody itemBody) {
        // 경로 변수 'id'와 요청 본문 'itemBody'를 사용하여 업데이트할 내용을 담은 'ItemEntity' 객체를 생성합니다.
        ItemEntity itemEntity = new ItemEntity(Integer.valueOf(id), itemBody.getName(), itemBody.getType(), itemBody.getPrice(),
                itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());

        // Repository를 호출하여 해당 ID의 아이템을 'itemEntity'의 내용으로 업데이트하고, 업데이트된 엔티티를 반환받습니다.
        ItemEntity itemEntityUpdated = electronicStoreItemRepository.updateItemEntity(Integer.valueOf(id), itemEntity);

        // 업데이트된 엔티티를 클라이언트에게 전달할 DTO(Item) 객체로 변환합니다.
        Item itemUpdated = new Item(itemEntityUpdated);

        // 업데이트된 아이템 정보를 클라이언트에게 반환합니다.
        return itemUpdated;
    }
}
