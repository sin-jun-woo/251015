-- 'item'이라는 이름의 새로운 테이블을 생성하는 SQL 구문입니다.
CREATE TABLE item (
    -- 'id' 컬럼: 정수(INT) 타입이며, 새로운 데이터가 추가될 때마다 값이 1씩 자동 증가(AUTO_INCREMENT)합니다.
    -- 이 컬럼은 테이블의 기본 키(PRIMARY KEY)로, 각 행(row)을 고유하게 식별하는 역할을 합니다.
    id INT AUTO_INCREMENT PRIMARY KEY,

    -- 'name' 컬럼: 최대 50글자의 문자열(VARCHAR(50))을 저장합니다.
    -- NOT NULL: 이 컬럼은 비어 있을 수 없습니다. (반드시 값이 있어야 함)
    -- UNIQUE: 이 컬럼의 모든 값은 테이블 내에서 중복될 수 없습니다.
    name VARCHAR(50) NOT NULL UNIQUE,

    -- 'type' 컬럼: 최대 20글자의 문자열(VARCHAR(20))을 저장합니다.
    -- NOT NULL: 이 컬럼은 비어 있을 수 없습니다.
    type VARCHAR(20) NOT NULL,

    -- 'price' 컬럼: 정수(INT) 타입의 가격 정보를 저장합니다.
    -- (제약 조건이 없으므로 값이 비어있을 수 있습니다.)
    price INT,

    -- 'cpu' 컬럼: 최대 30글자의 문자열(VARCHAR(30))로 CPU 정보를 저장합니다.
    -- (값이 비어있을 수 있습니다.)
    cpu VARCHAR(30),

    -- 'capacity' 컬럼: 최대 30글자의 문자열(VARCHAR(30))로 용량 정보를 저장합니다.
    -- (값이 비어있을 수 있습니다.)
    capacity VARCHAR(30)
);
