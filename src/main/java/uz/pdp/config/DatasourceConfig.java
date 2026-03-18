package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
@Configuration
@Component
public class DatasourceConfig {


    @Bean
    public DataSource dataSource(){
            DriverManagerDataSource dataSource = new DriverManagerDataSource();
            dataSource.setDriverClassName("org.postgresql.Driver");
            dataSource.setUrl("jdbc:postgresql://localhost:5432/lib");
            dataSource.setUsername("postgres");
            dataSource.setPassword("112");
            return  dataSource;
    }
@Bean
    public JdbcTemplate jdbcTemplate(){
        /*JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource());*/
        return new JdbcTemplate(dataSource());
    }


}
