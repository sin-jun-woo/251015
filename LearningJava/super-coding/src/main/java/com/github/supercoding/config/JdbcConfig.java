// 이 파일이 속한 패키지를 선언합니다. 설정(Configuration) 관련 클래스들이 모여있는 경로입니다.
package com.github.supercoding.config;

// Spring 프레임워크의 어노테이션과 클래스들을 import 합니다.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

// 데이터베이스 연결을 위한 표준 Java 인터페이스를 import 합니다.
import javax.sql.DataSource;

// @Configuration: 이 클래스가 Spring의 설정 파일임을 나타냅니다.
// Spring 컨테이너는 이 클래스를 스캔하여 여기에 정의된 Bean들을 애플리케이션 컨텍스트에 등록합니다.
@Configuration
public class JdbcConfig {

    // @Bean: 이 메소드가 반환하는 객체를 Spring 컨테이너가 관리하는 Bean으로 등록하라는 의미입니다.
    // 메소드 이름('dataSource')이 이 Bean의 기본 이름이 됩니다.
    @Bean
    public DataSource dataSource(){
        // Spring에서 제공하는 간단한 DataSource 구현체입니다. 매번 새로운 커넥션을 생성합니다.
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

        // 데이터베이스 연결에 필요한 사용자 이름을 설정합니다.
        dataSource.setUsername("root");
        // 데이터베이스 연결에 필요한 비밀번호를 설정합니다.
        dataSource.setPassword("wnsdn0204");
        // 사용할 JDBC 드라이버의 클래스 이름을 설정합니다. 여기서는 MySQL 드라이버를 사용합니다.
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        // 데이터베이스에 연결하기 위한 URL을 설정합니다.
        // 형식: jdbc:mysql://[호스트]:[포트]/[데이터베이스명]?[옵션]
        // useUnicode=true&characterEncoding=UTF-8: 한글 등 다국어 문자가 깨지지 않도록 인코딩 설정을 추가합니다.
        dataSource.setUrl("jdbc:mysql://localhost:3306/chapter_95?useUnicode=true&characterEncoding=UTF-8");

        // 설정이 완료된 DataSource 객체를 반환합니다.
        return dataSource;
    }

    // @Bean: 'JdbcTemplate'을 Spring Bean으로 등록합니다.
    @Bean
    public JdbcTemplate jdbcTemplate(){
        // JdbcTemplate 객체를 생성하여 반환합니다.
        // 생성자의 인자로 위에서 정의한 dataSource() 메소드를 호출하여 DataSource Bean을 주입받습니다.
        // 이를 통해 JdbcTemplate은 어떤 데이터베이스에 연결해야 하는지 알게 됩니다.
        return new JdbcTemplate(dataSource());
    }
}
