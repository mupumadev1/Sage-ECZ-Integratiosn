package com.sageeczservice.repository.logrepo;

import com.sageeczservice.entity.mysql_entity.SESLogs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogsRepository extends JpaRepository<SESLogs,Integer> {
}
