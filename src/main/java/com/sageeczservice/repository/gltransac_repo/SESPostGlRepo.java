package com.sageeczservice.repository.gltransac_repo;

import com.sageeczservice.entity.mssql_entity.gltransac.SESPostGlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.sql.Date;
import java.util.List;

public interface SESPostGlRepo extends JpaRepository<SESPostGlEntity, Long> {
    @Query("SELECT MAX(cAuditNumber) FROM  SESPostGlEntity ")
    String findMaxValueOfAuditNumber();

    @Query("SELECT MAX(autoIdx) FROM  SESPostGlEntity ")
    Long findMaxValueOfId();

    @Query("SELECT d.txDate, d.period FROM SESPostGlEntity d ORDER BY d.dtStamp DESC")
    List<Object> getMostRecentDate();


    boolean existsByReference(String transactionReference);

}
