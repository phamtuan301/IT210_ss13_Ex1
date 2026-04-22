package com.example.it210_ss13_ex1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();

        sessionFactory.setDataSource(dataSource());
        sessionFactory.setPackagesToScan("com.pharmacy.entity");

        Properties props = new Properties();


        props.put("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        props.put("hibernate.connection.url", "jdbc:mysql://localhost:3307/pharmacy_db");
        props.put("hibernate.connection.username", "root");
        props.put("hibernate.connection.password", "3001");


        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");


        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");


        props.put("hibernate.hbm2ddl.auto", "update");

        sessionFactory.setHibernateProperties(props);

        return sessionFactory;
    }
}
