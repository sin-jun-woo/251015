// 이 파일이 속한 패키지를 선언합니다.
package com.github.supercoding.web.controller;

// 필요한 클래스들을 import 합니다.
import com.github.supercoding.repository.ElectronicStoreLtemRepository; // 오타가 있는 클래스명입니다. (Ltem -> Item)
import com.github.supercoding.repository.ItemEntity;
import com.github.supercoding.web.dto.Item;
import com.github.supercoding.web.dto.ItemBody;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// @RestController: 이 클래스가 RESTful 웹 서비스의 컨트롤러임을 나타냅니다.
// 이 어노테이션이 붙은 클래스의 메소드들은 기본적으로 HTTP Response Body에 직접 데이터를 작성하게 됩니다. (주로 JSON 형태)
@RestController
// @RequestMapping("/api"): 이 컨트롤러의 모든 메소드에 대한 공통 URL 경로를 '/api'로 지정합니다.
// 예를 들어, @GetMapping("/items")는 실제로는 '/api/items' 경로에 매핑됩니다.
@RequestMapping("/api")
public class ElectronicStoreController {

    // 'ElectronicStoreLtemRepository' 타입의 private 멤버 변수를 선언합니다.
    // 데이터베이스와 상호작용하는 Repository 객체를 저장하기 위해 사용됩니다.
    private ElectronicStoreLtemRepository electronicStoreLtemRepository;

    // 생성자(Constructor)입니다. Spring의 의존성 주입(Dependency Injection)을 통해
    // 'ElectronicStoreLtemRepository'의 인스턴스를 외부에서 주입받습니다.
    public ElectronicStoreController(ElectronicStoreLtemRepository electronicStoreLtemRepository) {
        this.electronicStoreLtemRepository = electronicStoreLtemRepository;
    }

    // 아이템 ID를 순차적으로 생성하기 위한 static 변수입니다.
    private static int serialItemId = 1;

    // (현재는 일부 메소드에서만 사용) 아이템 데이터를 메모리에 저장하는 리스트입니다.
    // 애플리케이션이 시작될 때 초기 데이터로 채워집니다.
    private List<Item> items = new ArrayList<>(Arrays.asList(
            new Item(String.valueOf(serialItemId++), "Apple iPhone 12 Pro Max", "Smartphone", 1490000, "A14 Bionic", "512GB"),
            new Item(String.valueOf(serialItemId++), "Samsung Galaxy S21 Ultra", "Smartphone", 1690000, "Exynos 2100", "256GB"),
            new Item(String.valueOf(serialItemId++), "Google Pixel 6 Pro", "Smartphone", 1290000, "Google Tensor", "128GB"),
            new Item(String.valueOf(serialItemId++), "Dell XPS 15", "Laptop", 2290000, "Intel Core i9", "1TB SSD"),
            new Item(String.valueOf(serialItemId++), "Sony Alpha 7 III", "Mirrorless Camera", 2590000, "BIONZ X", "No internal storage"),
            new Item(String.valueOf(serialItemId++), "Microsoft Xbox Series X", "Gaming Console", 499000, "Custom AMD Zen 2", "1TB SSD")));

    // 1. 모든 아이템 조회(GET)
    // @GetMapping("/items"): HTTP GET 요청을 '/api/items' 경로로 매핑합니다.
    @GetMapping("/items")
    public List<Item> findAllItem() {
        // Repository를 통해 모든 아이템 엔티티(ItemEntity) 목록을 데이터베이스에서 조회합니다.
        List<ItemEntity> itemEntities = electronicStoreLtemRepository.findAllItems();

        // 조회된 엔티티 목록(itemEntities)을 클라이언트에게 전달할 DTO(Item) 목록으로 변환합니다.
        // Java Stream API를 사용합니다. (Item::new는 itemEntity -> new Item(itemEntity)와 동일)
        return itemEntities.stream().map(Item::new).collect(Collectors.toList());
    }

    // 2. 새로운 아이템 등록(POST)
    // @PostMapping("/items"): HTTP POST 요청을 '/api/items' 경로로 매핑합니다.
    // @RequestBody ItemBody itemBody: HTTP 요청의 본문(body)에 있는 JSON 데이터를 'ItemBody' 객체로 변환하여 받습니다.
    @PostMapping("/items")
    public String registerItem(@RequestBody ItemBody itemBody) {
        // -- 주석 처리된 이전 로직 (메모리 리스트에 저장) --
        // Item newItem = new Item(serialItemId++, itemBody);
        // items.add(newItem);
        // return "ID : " + newItem.getId();

        // 요청 본문(itemBody)의 데이터를 사용하여 데이터베이스에 저장할 'ItemEntity' 객체를 생성합니다.
        // id는 데이터베이스에서 자동 생성되므로 null로 설정합니다.
        ItemEntity itemEntity = new ItemEntity(null, itemBody.getName(), itemBody.getType(), itemBody.getPrice(), itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());

        // Repository를 통해 ItemEntity를 데이터베이스에 저장하고, 생성된 ID를 반환받습니다.
        Integer itemId = electronicStoreLtemRepository.saveItem(itemEntity);
        // 생성된 아이템의 ID를 포함한 문자열을 클라이언트에게 반환합니다.
        return "ID: " + itemId;
    }

    // 3. ID Path 로 아이템 조회(GET)
    // @GetMapping("/items/{id}"): HTTP GET 요청을 '/api/items/{id}'와 같은 동적인 경로로 매핑합니다.
    // {id} 부분은 경로 변수(Path Variable)로, URL 경로의 일부가 값으로 사용됩니다.
    @GetMapping("/items/{id}")
    public Item findItemByPathId(@PathVariable String id) {
        // (주의: 이 메소드는 데이터베이스가 아닌 메모리의 'items' 리스트를 조회하고 있습니다.)
        // 'items' 리스트에서 경로 변수 'id'와 일치하는 ID를 가진 아이템을 찾습니다.
        Item itemFounded = items.stream()
                                .filter((item -> item.getId().equals(id))) // id가 일치하는 아이템만 필터링
                                .findFirst() // 필터링된 결과 중 첫 번째 아이템을 가져옴
                                .orElseThrow(() -> new RuntimeException()); // 없으면 예외 발생

        // 찾은 아이템을 반환합니다.
        return itemFounded;
    }

    // 4. 쿼리 파라미터로 ID 조회
    // @GetMapping("/items-query"): HTTP GET 요청을 '/api/items-query' 경로로 매핑합니다.
    // @RequestParam("id") String id: URL의 쿼리 파라미터(?id=1)에서 'id' 값을 추출하여 문자열 'id' 변수에 할당합니다.
    @GetMapping("/items-query")
    public Item findItemByQueryId(@RequestParam("id") String id) {
        // (주의: 이 메소드는 데이터베이스가 아닌 메모리의 'items' 리스트를 조회하고 있습니다.)
        // 'items' 리스트에서 쿼리 파라미터 'id'와 일치하는 ID를 가진 아이템을 찾습니다.
        Item itemFounded = items.stream()
                                .filter((item -> item.getId().equals(id)))
                                .findFirst().orElseThrow(() -> new RuntimeException());

        // 찾은 아이템을 반환합니다.
        return itemFounded;
    }

    // 5. 여러 ID 쿼리 파라미터로 조회(GET)
    // @GetMapping("/items-queries"): HTTP GET 요청을 '/api/items-queries' 경로로 매핑합니다.
    // @RequestParam("id") List<String> ids: 쿼리 파라미터로 여러 개의 'id' 값을 받습니다. (예: ?id=1&id=2&id=3)
    @GetMapping("/items-queries")
    public List<Item> findItemByQueryIds(@RequestParam("id") List<String> ids) {
        // (주의: 이 메소드는 데이터베이스가 아닌 메모리의 'items' 리스트를 조회하고 있습니다.)
        // 성능 향상을 위해 List를 Set으로 변환합니다. (contains 연산이 더 빠름)
        Set<String> idSet = ids.stream().collect(Collectors.toSet());
        // 'items' 리스트에서 'idSet'에 포함된 ID를 가진 아이템들만 필터링하여 새로운 리스트를 만듭니다.
        List<Item> itemsFound = items.stream()
                                .filter((item -> idSet.contains(item.getId())))
                                .collect(Collectors.toList());

        // 찾은 아이템들의 리스트를 반환합니다.
        return itemsFound;
    }

    // 6. Path ID로 아이템 삭제(DELETE)
    // @DeleteMapping("/items/{id}"): HTTP DELETE 요청을 '/api/items/{id}' 경로로 매핑합니다.
    @DeleteMapping("/items/{id}")
    public String deleteItemByPathId(@PathVariable String id) {
        // (주의: 이 메소드는 데이터베이스가 아닌 메모리의 'items' 리스트에서 아이템을 삭제합니다.)
        // 삭제할 아이템을 먼저 찾습니다.
        Item itemFounded = items.stream()
                .filter((item -> item.getId().equals(id)))
                .findFirst().orElseThrow(() -> new RuntimeException());

        // 리스트에서 해당 아이템을 제거합니다.
        items.remove(itemFounded);

        // 삭제 완료 메시지를 반환합니다.
        return "Object with id = " + itemFounded.getId() + " has been deleted";
    }

    // 7. Path ID와 Body로 업데이트(UPDATE)
    // @PutMapping("/items/{id}"): HTTP PUT 요청을 '/api/items/{id}' 경로로 매핑합니다. 리소스를 전체 업데이트할 때 사용됩니다.
    @PutMapping("/items/{id}")
    public Item updateItem(@PathVariable String id, @RequestBody ItemBody itemBody){
        // -- 주석 처리된 이전 로직 (메모리 리스트에서 업데이트) --
        // Item itemFounded = items.stream()
        //         .filter((item -> item.getId().equals(id)))
        //         .findFirst().orElseThrow(() -> new RuntimeException());
        //
        // items.remove(itemFounded);
        //
        // Item itemUpdated = new Item(Integer.valueOf(id), itemBody);
        // items.add(itemUpdated);
        //
        // return itemUpdated;

        // 경로 변수 'id'를 정수(Integer)로 변환합니다.
        Integer idInt = Integer.valueOf(id);
        // 요청 본문(itemBody)과 id를 사용하여 업데이트할 내용을 담은 'ItemEntity' 객체를 생성합니다.
        ItemEntity itemEntity = new ItemEntity(idInt, itemBody.getName(), itemBody.getType(), itemBody.getPrice(), itemBody.getSpec().getCpu(), itemBody.getSpec().getCapacity());

        // Repository를 호출하여 해당 ID의 아이템을 'itemEntity'의 내용으로 업데이트하고, 업데이트된 엔티티를 반환받습니다.
        ItemEntity itemEntityUpdated = electronicStoreLtemRepository.updateItemEntity(idInt, itemEntity);

        // 업데이트된 엔티티를 클라이언트에게 전달할 DTO(Item) 객체로 변환합니다.
        Item itemUpdated = new Item(itemEntityUpdated);

        // 업데이트된 아이템 정보를 클라이언트에게 반환합니다.
        return itemUpdated;
    }
}
