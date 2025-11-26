package com.sageeczservice.webConfig;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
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
        basePackages = {"com.sageeczservice.repository.cb_batch_repo",
                "com.sageeczservice.repository.accounts_repo"},
        entityManagerFactoryRef = "SESEntityManager",
        transactionManagerRef = "SESTransactionManager")
public class SESTransactionsAutoConfiguration {

    @Primary
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSourceProperties SESSpringDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean
    public DataSource SESSpringDataSource() {
        return SESSpringDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean SESEntityManager() {
        LocalContainerEntityManagerFactoryBean em
                = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(SESSpringDataSource());
        em.setPackagesToScan(
                "com.sageeczservice.entity.mssql_entity.cb_batch",
                "com.sageeczservice.entity.mssql_entity.accounts");
        em.setPersistenceProviderClass(HibernatePersistenceProvider.class);
        em.setJpaProperties(getJpaProperties());
        return em;
    }

    @Bean
    @Primary
    public PlatformTransactionManager SESTransactionManager() {
        return new JpaTransactionManager(Objects.requireNonNull(SESEntityManager().getObject()));
    }

    private Properties getJpaProperties() {
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.SQLServerDialect");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        return props;
    }
}

/*package com.sageeczservice.webConfig;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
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
        basePackages = {"com.sageeczservice.repository.voucher_repo",
                        "com.sageeczservice.repository.accounts_repo"},
        entityManagerFactoryRef ="SESVouchersEntityManager",
        transactionManagerRef = "SESVouchersTransactionManager")
public class SESTransactionsAutoConfiguration {
    @Primary
    @Bean
    @ConfigurationProperties(prefix = "spring.datasource")
    public DataSourceProperties VoucherDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean
    public DataSource VoucherDataSource() {
        return VoucherDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean
    @Primary
    public LocalContainerEntityManagerFactoryBean SESVouchersEntityManager() {
        LocalContainerEntityManagerFactoryBean em
                = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(VoucherDataSource());
        em.setPackagesToScan(
                "com.sageeczservice.entity.mssql_entity.vouchers",
                "com.sageeczservice.entity.mssql_entity.accounts");
        em.setPersistenceProviderClass(HibernatePersistenceProvider.class);
        em.setJpaProperties(getJpaProperties());
        return em;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean SESAccountsEntityManager() {
        LocalContainerEntityManagerFactoryBean em
                = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(VoucherDataSource());
        em.setPackagesToScan(
                "com.sageeczservice.entity.mssql_entity.accounts");
        em.setPersistenceProviderClass(HibernatePersistenceProvider.class);
        em.setJpaProperties(getJpaProperties());
        return em;
    }

    @Bean
    @Primary
    public PlatformTransactionManager SESVouchersEntityTransactionManager() {
        return new JpaTransactionManager(Objects.requireNonNull(SESVouchersEntityManager().getObject()));
    }

    @Bean
    public PlatformTransactionManager SESAccountsEntityTransactionManager() {
        return new JpaTransactionManager(Objects.requireNonNull(SESAccountsEntityManager().getObject()));
    }

    private Properties getJpaProperties() {
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.SQLServerDialect");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        return props;
    }
}*/