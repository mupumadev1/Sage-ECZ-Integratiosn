package com.sageeczservice.repository.cb_batch_repo;

import com.sageeczservice.entity.mssql_entity.cb_batch.SESBtblCbBatchesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SESBtclCbBatchesRepo extends JpaRepository<SESBtblCbBatchesEntity,Long> {
    @Query("SELECT MAX(idBatches) FROM  SESBtblCbBatchesEntity ")
    Long findMaxValueOfBatchId();

    @Query("SELECT idBatches FROM SESBtblCbBatchesEntity WHERE iGlBankAccId = ?1")
    Integer getBatchIdByAccId(int acclink);

    boolean existsBycBatchNo(String batchNo);

}
