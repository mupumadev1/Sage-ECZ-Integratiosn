package com.sageeczservice.controller;

import com.sageeczservice.dto.TransactionRequest;
import com.sageeczservice.dto.TransactionResponse;
import com.sageeczservice.entity.mysql_entity.SESLogs;
import com.sageeczservice.repository.accounts_repo.SESAccountsRespository;
import com.sageeczservice.repository.cb_batch_repo.SESBtclCbBatchLinesRepo;
import com.sageeczservice.repository.cb_batch_repo.SESBtclCbBatchesRepo;
import com.sageeczservice.service.SESService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("api/Transactions/PostCBTxn")
public class SESController {

    private HttpServletRequest request;
    private String getClientIp() {
        String remoteAddr = "";
        if (request != null) {
            remoteAddr = request.getHeader("X-FORWARDED-FOR");
            if (remoteAddr == null || "".equals(remoteAddr)) {
                remoteAddr = request.getRemoteAddr();
            }
        }

        return remoteAddr;
    }

    private final SESBtclCbBatchLinesRepo batchLinesRepo;
    private final SESBtclCbBatchesRepo batchesRepo;
    private final SESAccountsRespository accountsRespository;
    private final SESService service;
    private final SESLogs translog;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public TransactionResponse postTransactions(@RequestBody TransactionRequest req) {
        LocalDate date = LocalDate.now();
        TransactionResponse transactionResponse = new TransactionResponse();
        if (req.getUser_id() != null) {
            if (req.getAmount() != 0.0) {
                if (req.getDescription() != null) {
                    if (req.getFinancial_institution() != null && service.getGLAccLink(req.getFinancial_institution()) !=0 ) {
                        if (req.getGeneral_ledger_account() != null && service.getGLAccLink(req.getGeneral_ledger_account()) != 0) {
                            if (req.getTransaction_reference() != null) {
                                if (!batchLinesRepo.existsBycReference(req.getTransaction_reference())) {
                                    translog.setDescription(req.getDescription());
                                    translog.setAmount(req.getAmount());
                                    translog.setUserId(req.getUser_id());
                                    translog.setTransactionDate(req.getTransaction_date());                                    translog.setTransactionReference(req.getTransaction_reference());
                                    translog.setGeneralLedgerAccount(req.getGeneral_ledger_account());
                                    translog.setPaymentMethod(req.getPayment_method());
                                    translog.setIpAddress(getClientIp());
                                    service.insertLog(translog);
                                    int lineNo = service.getLineNumber();
                                    int bankAccLink = service.getGLAccLink(req.getGeneral_ledger_account());
                                    int finAcclnk = service.getGLAccLink(req.getFinancial_institution());
                                    int idbatch = service.getBatchId(finAcclnk);
                                    if(service.createBatchLine(req,idbatch,bankAccLink,lineNo)){
                                        transactionResponse.setResponseCode(01);
                                        transactionResponse.setResponseMessage("Transaction Saved Successfully");
                                        return transactionResponse;
                                    }
                                    else{
                                        transactionResponse.setResponseCode(02);
                                        transactionResponse.setResponseMessage("Transaction Not Saved");
                                        return transactionResponse;
                                    }
                                } else {
                                    transactionResponse.setResponseCode(02);
                                    transactionResponse.setResponseMessage("Transaction Reference is a duplicate ");
                                    return transactionResponse;

                                }
                            } else {
                                transactionResponse.setResponseCode(02);
                                transactionResponse.setResponseMessage("Missing Transaction Reference");
                                return transactionResponse;
                            }
                        } else {
                            transactionResponse.setResponseCode(02);
                            transactionResponse.setResponseMessage("Missing or Invalid General Ledger Account");
                            return transactionResponse;
                        }
                    } else {
                        transactionResponse.setResponseCode(02);
                        transactionResponse.setResponseMessage("Missing or Invalid Financial Institution");
                        return transactionResponse;

                    }
                } else {
                    transactionResponse.setResponseCode(02);
                    transactionResponse.setResponseMessage("Missing Transaction Description");
                    return transactionResponse;
                }
            } else {
                transactionResponse.setResponseCode(02);
                transactionResponse.setResponseMessage("Missing Transaction Amount");
                return transactionResponse;

            }
        } else {
            transactionResponse.setResponseCode(02);
            transactionResponse.setResponseMessage("Missing User ID");
            return transactionResponse;
        }
    }
    @GetMapping("/createMNOBatch")
    TransactionResponse createMNOBatch(@RequestParam("desc") String desc ,@RequestParam("mno") int req){
        TransactionResponse transactionResponse = new TransactionResponse();
        if (service.createMNOBatch(req, desc)){
           transactionResponse.setResponseCode(01);
           transactionResponse.setResponseMessage("MNO Batch Created");
           return transactionResponse;
       }
       else{
           transactionResponse.setResponseCode(02);
           transactionResponse.setResponseMessage("Transaction Not Saved");
           return transactionResponse;
       }
    }
    @GetMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ResponseEntity<TransactionResponse> showVoucherId() {
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionResponse.setResponseCode(01);
        transactionResponse.setResponseMessage("A Test Response Message");
        return ResponseEntity.ok(transactionResponse);
    }
}
