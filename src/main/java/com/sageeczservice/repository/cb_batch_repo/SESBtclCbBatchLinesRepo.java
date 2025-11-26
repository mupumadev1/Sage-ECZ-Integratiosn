package com.sageeczservice.repository.cb_batch_repo;

import com.sageeczservice.entity.mssql_entity.cb_batch.SESBtblCbBatchLinesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SESBtclCbBatchLinesRepo extends JpaRepository<SESBtblCbBatchLinesEntity, Long> {
    boolean existsBycReference(String reference);
    @Query("SELECT MAX (iCbBatchLinesReconId) FROM SESBtblCbBatchLinesEntity ")
    Integer findMaxLineNumber();
}
