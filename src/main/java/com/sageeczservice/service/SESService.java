package com.sageeczservice.service;

import com.sageeczservice.dto.TransactionRequest;
import com.sageeczservice.dto.TransactionResponse;
import com.sageeczservice.entity.mssql_entity.cb_batch.SESBtblCbBatchLinesEntity;
import com.sageeczservice.entity.mssql_entity.cb_batch.SESBtblCbBatchesEntity;
import com.sageeczservice.entity.mysql_entity.SESLogs;
import com.sageeczservice.repository.accounts_repo.SESAccountsRespository;
import com.sageeczservice.repository.cb_batch_repo.SESBtclCbBatchLinesRepo;
import com.sageeczservice.repository.cb_batch_repo.SESBtclCbBatchesRepo;
import com.sageeczservice.repository.logrepo.LogsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SESService {

   // private final SESPostGlRepo sesPostGlRepository;
    private final SESAccountsRespository accountsRespository;
    private final LogsRepository logsRepository;
    private final SESBtclCbBatchesRepo btclCbBatchesRepo;
    private final SESBtclCbBatchLinesRepo btblCbBatchLinesRepo;

    public int getMaxID() {
        Long maxID = btclCbBatchesRepo.findMaxValueOfBatchId();
        int maxId = maxID.intValue();
        return ++maxId;
    }

  /*  public String getMaxAuditNo() {
        String maxAuditNo = sesPostGlRepository.findMaxValueOfAuditNumber();
        double maxANo = Double.parseDouble(maxAuditNo);
        return String.valueOf(++maxANo);
    }*/
    public Integer getLineNumber(){
       Integer lineNo = btblCbBatchLinesRepo.findMaxLineNumber();
       if (lineNo != null){
           return ++lineNo;
       }
       else return 1;
    }
    public Integer getBatchId(int acc_link) {
        Integer batchId = btclCbBatchesRepo.getBatchIdByAccId(acc_link);
        if (batchId != null) {
            return batchId;
        } else {
            return 0;
        }

    }

    public int getGLAccLink(String GL_Acc) {
        Integer acc_link = accountsRespository.findFirstByAccountLink(GL_Acc);
        if (acc_link != null) {
            return acc_link;
        } else {
            return 0;
        }
    }

    public void insertLog(SESLogs log) {
        try {

            SESLogs newLog = SESLogs.builder()
                    .userId(log.getUserId())
                    .ipAddress(log.getIpAddress())
                    .description(log.getDescription())
                    .amount(log.getAmount())
                    .generalLedgerAccount(log.getGeneralLedgerAccount())
                    .transactionDate(log.getTransactionDate())
                    .timestamp(log.getTimestamp())
                    .transactionReference(log.getTransactionReference())
                    .paymentMethod(log.getPaymentMethod())
                    .build();
            SESLogs savedEntity = logsRepository.save(newLog);
            Optional<SESLogs> fetchedEntity = logsRepository.findById(savedEntity.getId());
            if (fetchedEntity.isPresent()) {
                System.out.print("Saved Log");
            } else {
                System.out.print("Not saved");
            }
        } catch (Exception e) {
            System.out.print(e);
        }
    }

    public int checkPeriod(Date date, int period) {
        LocalDate todaysDate = LocalDate.now();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = formatter.format(date);
        LocalDate localDate = LocalDate.parse(formattedDate);
        int monthObj = localDate.getMonthValue();
        int thisMonth = todaysDate.getMonthValue();
        int dif = monthObj - thisMonth;
        if (Math.abs(dif) == 0) {

            return period;
        } else {
            return period + Math.abs(dif);
        }
    }

    public boolean createMNOBatch(int MnoAcclink,String desc) {
        LocalDate todaysDate = LocalDate.now();
        SESBtblCbBatchesEntity sesBtblCbBatches = SESBtblCbBatchesEntity.builder()
                .idBatches(getMaxID())
                .cBatchNo("CB")
                .cBatchDesc(desc)
                .bModuleGl(true)
                .bModuleAp(false)
                .bModuleAr(false)
                .iInputTaxId(0)
                .iInputTaxAccId(0)
                .iOutputTaxAccId(0)
                .bCalcTax(false)
                .iTrCodeId(1)
                .bClearBatch(true)
                .iDateLineOpt(1)
                .dDefDate(Date.valueOf(todaysDate))
                .iRefLineOpt(1)
                .cDefRef("")
                .iDescLineOpt(1)
                .cDefDesc("")
                .iGlBankAccId(MnoAcclink)
                .iGlarAccId(0)
                .iGlapAccId(0)
                .iDefModule(0)
                .bAllowDisc(false)
                .iArDiscTrCodeId(0)
                .iApDiscTrCodeId(0)
                .cDiscDesc("Discount")
                .bCheckedOut(false)
                .bDupRefs(true)
                .bPrintCheque(false)
                .bIncludeBankStatement(false)
                .iMaxRecur(0)
                .iBatchPosted(null)
                .cBatchRef("")
                .fValidationTotDeposits(0.0)
                .fValidationTotPayments(0.0)
                .iCurrencyId(0)
                .bPromptGlobalChanges(false)
                .bTransDateOnCheque(false)
                .dDateBatchCreated(Date.valueOf(todaysDate))
                .iAgentBatchCreated(1)
                .iAgentCheckedOut(0)
                .bApplySettDisc(false)
                .bAllowZeroValues(false)
                .bArAllowLinkedAccounts(false)
                .bInterBranchBatch(false)
                .iBranchLoanAccountId(0)
                .bOnlyAllowForCurrency(false)
                .dProcessedDate(Date.valueOf(todaysDate))
                .bAutoAllocBbForward(false)
                .bAutoAllocOpenItem(false)
                .bEftsExport(false)
                .btblCbBatchesIBranchId(0)
                .btblCbBatchesDCreatedDate(null)
                .btblCbBatchesDModifiedDate(null)
                .btblCbBatchesICreatedBranchId(null)
                .btblCbBatchesIModifiedBranchId(null)
                .btblCbBatchesICreatedAgentId(null)
                .btblCbBatchesIModifiedAgentId(null)
                .btblCbBatchesIChangeSetId(null)
                .btblCbBatchesChecksum(null)
                .bAutoAllocByReference(null)
                .xBankAccAttribute(null)
                .xArAccAttribute(null)
                .xApAccAttribute(null)
                .xInputTaxAccAttribute(null)
                .xOutputTaxAccAttribute(null)
                .build();
        SESBtblCbBatchesEntity obj = btclCbBatchesRepo.save(sesBtblCbBatches);
        Optional<SESBtblCbBatchesEntity> fetchedObj = btclCbBatchesRepo.findById((long) obj.getIdBatches());
        if (fetchedObj.isPresent()){
        return true;
        }
        else{
            return false;
        }
    }
    public boolean createBatchLine(TransactionRequest transactionRequest,int iDbatches,int accountLnk,int lineNo){
        System.out.print(iDbatches);
        LocalDate date = LocalDate.now();
        SESBtblCbBatchLinesEntity batchLinesEntity = SESBtblCbBatchLinesEntity.builder()
                .iBatchesId(iDbatches)
                .iSplitType(0)
                .iSplitGroup(0)
                .dTxDate(transactionRequest.getTransaction_date())
                .iModule(0)
                .iAccountId(accountLnk)
                .cDescription(transactionRequest.getDescription())
                .cReference(transactionRequest.getTransaction_reference())
                .fDebit(transactionRequest.getAmount())
                .fCredit(0.0)
                .bReconcile(false)
                .fTaxAmount(0.0)
                .iTaxTypeId(0)
                .iTaxAccountId(0)
                .iProjectId(0)
                .bPostDated(false)
                .fDiscPerc(0.0)
                .iDiscTrCodeId(0)
                .cDiscDesc("")
                .iDiscTaxTypeId(0)
                .iDiscTaxAccId(0)
                .fDiscTaxAmount(0.0)
                .cPayeeName(transactionRequest.getUser_id())
                .bPrintCheque(false)
                .bChequePrinted(false)
                .iRepId(0)
                .fExchangeRate(0.0)
                .fDebitForeign(0.0)
                .fCreditForeign(0.0)
                .fTaxAmountForeign(0.0)
                .fDiscTaxAmountForeign(0.0)
                .iCbBatchLinesReconId(lineNo)
                .fFcAccountAmount(0)
                .fFcAccountExchange(1)
                .fFcAccountDiscAmount(0)
                .fFcAccountDiscTax(0)
                .iSettDiscGroupId(0)
                .iSettDiscPostArapid(0)
                .cBankRef(null)
                .bIsPosted(false)
                .iMbPropertyId(0)
                .iMbPortionId(0)
                .iMbServiceId(0)
                .iMbPropertyPortionServiceId(0)
                .bMbOverride(false)
                .iMbMeterId(0)
                .btblCbBatchLinesIBranchId(0)
                .btblCbBatchLinesDCreatedDate(null)
                .btblCbBatchLinesDModifiedDate(null)
                .btblCbBatchLinesIModifiedBranchId(null)
                .btblCbBatchLinesICreatedAgentId(null)
                .btblCbBatchLinesIChangeSetId(null)
                .btblCbBatchLinesChecksum(null)
                .fFcAccountTaxAmount(0)
                .sagePayExtra1("")
                .sagePayExtra2("")
                .sagePayExtra3("")
                .cTaxCompanyName(null)
                .cTaxCompanyRegistration(null)
                .cTaxRegistration(null)
                .xAttribute(null)
                .iMajorIndustryCodeId(0)
                .build();
                 btblCbBatchLinesRepo.save(batchLinesEntity);
            return true;

    }
  /*  @Transactional
    public Boolean postTransaction(TransactionRequest transactionRequest) {
        try {
            LocalDate now = LocalDate.now();
            List<Object> currentDate = sesPostGlRepository.getMostRecentDate();
            if (!currentDate.isEmpty()) {
                Object[] row = (Object[]) currentDate.get(0);
                Date txDate = (Date) row[0];
                int period1 = (int) row[1];
                int period2 = checkPeriod(txDate, period1);
                System.out.print(period2);
                SESPostGlEntity sesPostGl = SESPostGlEntity.builder()
                        .autoIdx(getMaxID())
                        .txDate(transactionRequest.getTransaction_date())
                        .id("GL")
                        .accountLink(getGLAccLink(transactionRequest.getFinancial_institution()))
                        .trCodeId(1)
                        .debit(transactionRequest.getAmount())
                        .credit(0.0)
                        .iCurrencyId(0)
                        .fExchangeRate(0.0)
                        .fForeignDebit(0.0)
                        .fForeignCredit(0.0)
                        .description(transactionRequest.getDescription())
                        .taxTypeId(0)
                        .reference(transactionRequest.getTransaction_reference())
                        .orderNo("")
                        .extOrderNum("")
                        .cAuditNumber(getMaxAuditNo())
                        .taxAmount(0.0)
                        .fForeignTax(0.0)
                        .project(0)
                        .period(period2)
                        .drCrAccount(0)
                        .jobCodeLink(0)
                        .crcCheck(null)
                        .dtStamp(Date.valueOf(now))
                        .userName("Admin")
                        .iTaxPeriodId(null)
                        .cPayeeName(transactionRequest.getUser_id())
                        .bPrintCheque(false)
                        .cReference2("Customer Receipt")
                        .repId(0)
                        .fJcRepCost(0.0)
                        .iMfpid(0)
                        .bIsJcDocLine(false)
                        .bIsStglDocLine(false)
                        .iInvLineId(0)
                        .iTxBranchId(0)
                        .cBankRef(null)
                        .bPbtPaid(false)
                        .iGlTaxAccountId(0)
                        .bReconciled(false)
                        .postGlIBranchId(0)
                        .postGlDCreatedDate(null)
                        .postGlDModifiedDate(null)
                        .postGlIChangeSetId(null)
                        .postGlChecksum(null)
                        .iImportDeclarationId(0)
                        .xAttribute(null)
                        .iMajorIndustryCodeId(0)
                        .cHash(null)
                        .iKeyVersion(null)
                        .build();
                SESPostGlEntity sesPostGl2 = SESPostGlEntity.builder()
                        .autoIdx(getMaxID() + 1)
                        .txDate(transactionRequest.getTransaction_date())
                        .id("GL")
                        .accountLink(getGLAccLink(transactionRequest.getGeneral_ledger_account()))
                        .trCodeId(1)
                        .debit(0.0)
                        .credit(transactionRequest.getAmount())
                        .iCurrencyId(0)
                        .fExchangeRate(0.0)
                        .fForeignDebit(0.0)
                        .fForeignCredit(0.0)
                        .description(transactionRequest.getDescription())
                        .taxTypeId(0)
                        .reference(transactionRequest.getTransaction_reference())
                        .orderNo("")
                        .extOrderNum("")
                        .cAuditNumber(getMaxAuditNo())
                        .taxAmount(0.0)
                        .fForeignTax(0.0)
                        .project(0)
                        .period(period2)
                        .drCrAccount(0)
                        .jobCodeLink(0)
                        .crcCheck(null)
                        .dtStamp(Date.valueOf(now))
                        .userName("Admin")
                        .iTaxPeriodId(null)
                        .cPayeeName(transactionRequest.getUser_id())
                        .bPrintCheque(false)
                        .cReference2("Customer Receipt")
                        .repId(0)
                        .fJcRepCost(0.0)
                        .iMfpid(0)
                        .bIsJcDocLine(false)
                        .bIsStglDocLine(false)
                        .iInvLineId(0)
                        .iTxBranchId(0)
                        .cBankRef(null)
                        .bPbtPaid(false)
                        .iGlTaxAccountId(0)
                        .bReconciled(false)
                        .postGlIBranchId(0)
                        .postGlDCreatedDate(null)
                        .postGlDModifiedDate(null)
                        .postGlIChangeSetId(null)
                        .postGlChecksum(null)
                        .iImportDeclarationId(0)
                        .xAttribute(null)
                        .iMajorIndustryCodeId(0)
                        .cHash(null)
                        .iKeyVersion(null)
                        .build();
                log.info("object is : " + sesPostGl2);
                sesPostGlRepository.save(sesPostGl2);
                sesPostGlRepository.save(sesPostGl);
                return true;

            }

        } catch (Exception e) {
            TransactionResponse transactionResponse = new TransactionResponse();
            transactionResponse.setResponseCode(02);
            transactionResponse.setResponseMessage("Unable to post transaction " + e);
        }

        return false;
    }

    public Boolean postTransaction(TransactionRequest transactionRequest){
        try{
            SESPrPmtRecEntity sesPrPmtRec = SESPrPmtRecEntity.builder()
                    .idPrPmtRec(getMaxID())
                    .auditNo("0")
                    .bIsReceipt(true)
                    .iModule(0)
                    .iCustSuppGlAccId(getGLAccLink(transactionRequest.getGeneral_ledger_account()))
                    .iBankAccountId(getFinancialInstitutionAccLink(transactionRequest.getFinancial_institution()))
                    .iApAccId(0)
                    .iArAccId(5687)
                    .iGrpId(3)
                    .iTrAccId(1)
                    .iArTrAccId(0)
                    .fAmount(transactionRequest.getAmount())
                    .iTenderTypeId(1)
                    .dExtraDate(null)
                    .txDate(transactionRequest.getTransaction_date())
                    .reference(transactionRequest.getTransaction_reference())
                    .description(transactionRequest.getDescription())
                    .username("admin")
                    .cChequeNo("")
                    .iBankLink(0)
                    .cBankBranch("")
                    .cBankRefNo("")
                    .cEftAccountNo("")
                    .cAccountHolder("")
                    .cCardNo("")
                    .cCardType("")
                    .dCardExpiryDate("")
                    .cCardAuthCode("")
                    .bProcessUnprocessed("UnProcessed")
                    .bApproved(false)
                    .cCabNo("")
                    .cOwnerLessee("")
                    .cCurrencySymbol("ZMW")
                    .fExchangeRate(1)
                    .fHomeAmount(transactionRequest.getAmount())
                    .fForeignAmount(transactionRequest.getAmount())
                    .bIsHomeCurrency(true)
                    .iCurrencyLink(0)
                    .iVoucherId(4)
                    .cNarrative(transactionRequest.getDescription())
                    .fkIProjectId(0)
                    .bSpiltTrans(false)
                    .cAccountPayee(transactionRequest.getUser_id())
                    .bPostDated(false)
                    .bPostDatedChqCancelled(false)
                    .bIsPrinted(false)
                    .prPmtRecIBranchId(0)
                    .prPmtRecDCreatedDate(null)
                    .prPmtRecDModifiedDate(null)
                    .prPmtRecICreatedBranchId(null)
                    .prPmtRecIModifiedBranchId(null)
                    .prPmtRecICreatedAgentId(null)
                    .prPmtRecIModifiedAgentId(null)
                    .prPmtRecIChangeSetId(null)
                    .prPmtRecChecksum(null)
                    .iIncidentId(0)
                    .iIncidentTypeId(0)
                    .build();

            log.info( "object is : " +sesPrPmtRec);
            SESPrPmtRecEntity savedEntity = sesVoucherRecordsRepository.save(sesPrPmtRec);
            Optional<SESPrPmtRecEntity> fetchedEntity = sesVoucherRecordsRepository.findById(savedEntity.getIdPrPmtRec());
            if (fetchedEntity.isPresent()){
                return true;
            }

        }
        catch (Exception e) {
            TransactionResponse transactionResponse = new TransactionResponse();
            transactionResponse.setResponseCode(02);
            transactionResponse.setResponseMessage("Unable to post transaction " + e);

        }

        return false;

}*/

}
