package com.sageeczservice.webConfig;

import com.sageeczservice.entity.mysql_entity.SESLogs;
import org.hibernate.jpa.HibernatePersistenceProvider;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.Objects;
import java.util.Properties;

@Configuration
@PropertySource({"classpath:application.properties"})
@EnableJpaRepositories(
        basePackages = "com.sageeczservice.repository.logrepo",
        entityManagerFactoryRef = "SESLogsEntityManager",
        transactionManagerRef = "SESLogsTransactionManager")
@EntityScan("com.sageeczservice.entity.mysql_entity")
public class LogsAutoConfiguration {
    @Bean
    @ConfigurationProperties(prefix = "spring.second-datasource")
    public DataSourceProperties LogsDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    public DataSource LogsDataSource() {
        return LogsDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean SESLogsEntityManager() {
        LocalContainerEntityManagerFactoryBean em
                = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(LogsDataSource());
        em.setPackagesToScan(
                "com.sageeczservice.entity.mysql_entity");
        em.setPersistenceProviderClass(HibernatePersistenceProvider.class);
        em.setJpaProperties(getJpaProperties());
        return em;
    }
    @Bean
   public SESLogs sesLogs(){
        return new SESLogs();
   }

    @Bean
    public PlatformTransactionManager SESLogsTransactionManager() {

        return new JpaTransactionManager(Objects.requireNonNull(
                SESLogsEntityManager().getObject()));
    }

    private Properties getJpaProperties() {
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.SQLServerDialect");
        //props.put("hibernate.hbm2ddl.auto", "validate");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        return props;
    }

}


