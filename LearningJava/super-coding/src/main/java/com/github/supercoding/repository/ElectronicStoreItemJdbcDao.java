// 이 파일이 속한 패키지를 선언합니다.
package com.github.supercoding.repository;

// Spring JDBC 관련 클래스들을 import 합니다.
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

// java.util.List 인터페이스를 import 합니다.
import java.util.List;


// @Repository: 이 클래스가 데이터 접근 계층(DAO, Data Access Object)의 컴포넌트임을 Spring 프레임워크에 알립니다.
// Spring이 이 클래스를 스캔하여 빈(Bean)으로 등록하고 관리하게 됩니다.
@Repository
// 'ElectronicStoreLtemRepository' 인터페이스를 구현(implements)합니다.
// 인터페이스에 정의된 메소드들의 실제 동작을 이 클래스에서 구현해야 합니다.
public class ElectronicStoreItemJdbcDao implements ElectronicStoreLtemRepository {

    // 'JdbcTemplate'은 Spring에서 제공하는 클래스로, JDBC를 사용한 데이터베이스 작업을 더 쉽고 간결하게 만들어줍니다.
    // (예: 커넥션 관리, 예외 처리 등을 자동으로 처리)
    private JdbcTemplate jdbcTemplate;

    // 'RowMapper'는 데이터베이스 쿼리 결과(ResultSet)의 각 행(row)을 특정 자바 객체(여기서는 ItemEntity)로 변환하는 방법을 정의합니다.
    // static으로 선언하여 이 클래스의 모든 인스턴스가 동일한 RowMapper를 공유하게 하여 메모리를 효율적으로 사용합니다.
    static RowMapper<ItemEntity> itemEntityRowMapper = (((rs, rowNum) ->
            // 'rs' (ResultSet)에서 각 컬럼의 데이터를 가져와 'ItemEntity' 객체를 생성하여 반환합니다.
            new ItemEntity(
                    rs.getInt("id"), // 'id' 컬럼의 정수 값을 가져옵니다.
                    rs.getNString("name"), // 'name' 컬럼의 문자열 값을 가져옵니다. (NString은 다국어 지원에 유리)
                    rs.getNString("type"), // 'type' 컬럼의 문자열 값을 가져옵니다.
                    rs.getInt("price"), // 'price' 컬럼의 정수 값을 가져옵니다.
                    rs.getNString("cpu"), // 'cpu' 컬럼의 문자열 값을 가져옵니다.
                    rs.getNString("capacity")))); // 'capacity' 컬럼의 문자열 값을 가져옵니다.

    // 생성자(Constructor)입니다. Spring의 의존성 주입(DI)을 통해
    // 외부에서 생성된 'JdbcTemplate' 객체를 주입받아 멤버 변수 'jdbcTemplate'을 초기화합니다.
    public ElectronicStoreItemJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // 'ElectronicStoreLtemRepository' 인터페이스의 'findAllItems' 메소드를 재정의(Override)합니다.
    @Override
    public List<ItemEntity> findAllItems() {
        // jdbcTemplate.query()를 사용하여 SELECT 쿼리를 실행합니다.
        // "SELECT * FROM item": 'item' 테이블의 모든 데이터를 조회하는 SQL 문입니다.
        // 'itemEntityRowMapper': 조회된 각 행을 'ItemEntity' 객체로 변환하는 데 사용됩니다.
        // 최종적으로 'ItemEntity' 객체들의 리스트를 반환합니다.
        return jdbcTemplate.query("SELECT * FROM item", itemEntityRowMapper);
    }

    // 'saveItem' 메소드를 재정의합니다.
    @Override
    public Integer saveItem(ItemEntity itemEntity) {
        // jdbcTemplate.update()를 사용하여 INSERT, UPDATE, DELETE 쿼리를 실행합니다.
        // "INSERT INTO item(...) VALUES (?, ?, ?, ?, ?)"는 데이터를 삽입하는 SQL 문입니다. '?'는 파라미터 자리 표시자입니다.
        // 뒤따르는 itemEntity의 getter 메소드들이 순서대로 '?' 자리에 매핑됩니다.
        jdbcTemplate.update("INSERT INTO item(name, type, price, cpu, capacity) VALUES (?, ?, ?, ?, ?)",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity());

        // 방금 삽입한 아이템을 이름(name)으로 다시 조회하여 ID를 찾습니다.
        // jdbcTemplate.queryForObject()는 결과가 정확히 한 행일 때 사용합니다.
        ItemEntity itemEntityFound = jdbcTemplate.queryForObject("SELECT * FROM item WHERE name = ?", itemEntityRowMapper, itemEntity.getName());
        // 찾은 엔티티의 ID를 반환합니다.
        return itemEntityFound.getId();
    }

    // 'updateItemEntity' 메소드를 재정의합니다.
    @Override
    public ItemEntity updateItemEntity(Integer idInt, ItemEntity itemEntity) {
        // jdbcTemplate.update()를 사용하여 특정 ID를 가진 아이템의 정보를 수정합니다.
        jdbcTemplate.update("UPDATE item " +
                        "SET name = ?, type = ?, price = ?, cpu =?, capacity = ?" +
                        "WHERE id = ?",
                itemEntity.getName(), itemEntity.getType(), itemEntity.getPrice(),
                itemEntity.getCpu(), itemEntity.getCapacity(), idInt);

        // 업데이트된 아이템 정보를 다시 조회하여 반환합니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

    // 'deleteItem' 메소드를 재정의합니다.
    @Override
    public void deleteItem(int idInt) {
        // jdbcTemplate.update()를 사용하여 특정 ID를 가진 아이템을 삭제합니다.
        jdbcTemplate.update("DELETE FROM item WHERE id = ?", idInt);
    }

    // 'findItemById' 메소드를 재정의합니다.
    @Override
    public ItemEntity findItemById(Integer idInt) {
        // jdbcTemplate.queryForObject()를 사용하여 특정 ID를 가진 아이템 하나를 조회합니다.
        // 조회된 행은 'itemEntityRowMapper'에 의해 'ItemEntity' 객체로 변환되어 반환됩니다.
        return jdbcTemplate.queryForObject("SELECT * FROM item WHERE id = ?", itemEntityRowMapper, idInt);
    }

}
