-- 'item' 테이블에 데이터를 삽입(INSERT)하는 SQL 구문입니다.
-- 'id' 컬럼은 AUTO_INCREMENT 속성을 가지고 있으므로, 값을 직접 지정하지 않아도 데이터베이스가 자동으로 1부터 순차적으로 부여합니다.
-- 따라서 여기서는 id를 제외한 'name', 'type', 'price', 'cpu', 'capacity' 컬럼에 값을 넣습니다.
INSERT INTO item(name, type, price, cpu, capacity)
-- VALUES 키워드 뒤에 삽입할 실제 데이터의 묶음(행)을 나열합니다.
-- 각 괄호 () 안의 값들은 위에서 지정한 컬럼(name, type, price, cpu, capacity) 순서에 맞춰 하나의 행(row)을 구성합니다.
VALUES
    -- 1번 데이터: 'Apple iPhone 12 Pro Max'에 대한 정보
    ('Apple iPhone 12 Pro Max', 'Smartphone', 1490000, 'A14 Bionic', '512GB'),
    -- 2번 데이터: 'Samsung Galaxy S21 Ultra'에 대한 정보
    ('Samsung Galaxy S21 Ultra', 'Smartphone', 1690000, 'Exynos 2100', '256GB'),
    -- 3번 데이터: 'Google Pixel 6 Pro'에 대한 정보
    ('Google Pixel 6 Pro', 'Smartphone', 1290000, 'Google Tensor', '128GB'),
    -- 4번 데이터: 'Dell XPS 15'에 대한 정보
    ('Dell XPS 15', 'Laptop', 2290000, 'Intel Core i9', '1TB SSD'),
    -- 5번 데이터: 'Sony Alpha 7 III'에 대한 정보
    ('Sony Alpha 7 III', 'Mirrorless Camera', 2590000, 'BIONZ X', 'No internal storage'),
    -- 6번 데이터: 'Microsoft Xbox Series X'에 대한 정보
    ('Microsoft Xbox Series X', 'Gaming Console', 499000, 'Custom AMD Zen 2', '1TB SSD');
