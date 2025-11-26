package com.sageeczservice.repository.accounts_repo;

import com.sageeczservice.entity.mssql_entity.accounts.SESAccountsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SESAccountsRespository extends JpaRepository<SESAccountsEntity, Integer> {
    @Query("SELECT accountLink FROM SESAccountsEntity WHERE account = ?1 ")
    Integer findFirstByAccountLink(String keyword);

    @Query("SELECT accountLink,account,description FROM SESAccountsEntity where description = ?1")
    List<Object> findAccounts(String Keyword);
 ;


}
