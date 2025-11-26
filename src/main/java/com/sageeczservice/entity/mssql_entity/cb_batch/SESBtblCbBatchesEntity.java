package com.sageeczservice.entity.mssql_entity.cb_batch;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.Objects;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "_btblCbBatches", schema = "dbo", catalog = "ECZ 2023 Test2")
public class SESBtblCbBatchesEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "idBatches", nullable = false)
    private int idBatches;
    @Basic
    @Column(name = "cBatchNo", nullable = true, length = 50)
    private String cBatchNo;
    @Basic
    @Column(name = "cBatchDesc", nullable = true, length = 40)
    private String cBatchDesc;
    @Basic
    @Column(name = "bModuleGL", nullable = false)
    private boolean bModuleGl;
    @Basic
    @Column(name = "bModuleAR", nullable = false)
    private boolean bModuleAr;
    @Basic
    @Column(name = "bModuleAP", nullable = false)
    private boolean bModuleAp;
    @Basic
    @Column(name = "iInputTaxID", nullable = true)
    private Integer iInputTaxId;
    @Basic
    @Column(name = "iInputTaxAccID", nullable = true)
    private Integer iInputTaxAccId;
    @Basic
    @Column(name = "iOutputTaxID", nullable = true)
    private Integer iOutputTaxId;
    @Basic
    @Column(name = "iOutputTaxAccID", nullable = true)
    private Integer iOutputTaxAccId;
    @Basic
    @Column(name = "bCalcTax", nullable = false)
    private boolean bCalcTax;
    @Basic
    @Column(name = "iTrCodeID", nullable = true)
    private Integer iTrCodeId;
    @Basic
    @Column(name = "bClearBatch", nullable = false)
    private boolean bClearBatch;
    @Basic
    @Column(name = "iDateLineOpt", nullable = true)
    private Integer iDateLineOpt;
    @Basic
    @Column(name = "dDefDate", nullable = true)
    private Date dDefDate;
    @Basic
    @Column(name = "iRefLineOpt", nullable = true)
    private Integer iRefLineOpt;
    @Basic
    @Column(name = "cDefRef", nullable = true, length = 20)
    private String cDefRef;
    @Basic
    @Column(name = "iDescLineOpt", nullable = true)
    private Integer iDescLineOpt;
    @Basic
    @Column(name = "cDefDesc", nullable = true, length = 40)
    private String cDefDesc;
    @Basic
    @Column(name = "iGLBankAccID", nullable = true)
    private Integer iGlBankAccId;
    @Basic
    @Column(name = "iGLARAccID", nullable = true)
    private Integer iGlarAccId;
    @Basic
    @Column(name = "iGLAPAccID", nullable = true)
    private Integer iGlapAccId;
    @Basic
    @Column(name = "iDefModule", nullable = true)
    private Integer iDefModule;
    @Basic
    @Column(name = "bAllowDisc", nullable = false)
    private boolean bAllowDisc;
    @Basic
    @Column(name = "iARDiscTrCodeID", nullable = true)
    private Integer iArDiscTrCodeId;
    @Basic
    @Column(name = "iAPDiscTrCodeID", nullable = true)
    private Integer iApDiscTrCodeId;
    @Basic
    @Column(name = "cDiscDesc", nullable = true, length = 40)
    private String cDiscDesc;
    @Basic
    @Column(name = "bCheckedOut", nullable = true)
    private Boolean bCheckedOut;
    @Basic
    @Column(name = "bDupRefs", nullable = true)
    private Boolean bDupRefs;
    @Basic
    @Column(name = "bPrintCheque", nullable = false)
    private boolean bPrintCheque;
    @Basic
    @Column(name = "bIncludeBankStatement", nullable = false)
    private boolean bIncludeBankStatement;
    @Basic
    @Column(name = "iMaxRecur", nullable = true)
    private Integer iMaxRecur;
    @Basic
    @Column(name = "iBatchPosted", nullable = true)
    private Integer iBatchPosted;
    @Basic
    @Column(name = "cBatchRef", nullable = true, length = 50)
    private String cBatchRef;
    @Basic
    @Column(name = "fValidationTotDeposits", nullable = true, precision = 0)
    private Double fValidationTotDeposits;
    @Basic
    @Column(name = "fValidationTotPayments", nullable = true, precision = 0)
    private Double fValidationTotPayments;
    @Basic
    @Column(name = "iCurrencyID", nullable = true)
    private Integer iCurrencyId;
    @Basic
    @Column(name = "bPromptGlobalChanges", nullable = true)
    private Boolean bPromptGlobalChanges;
    @Basic
    @Column(name = "bTransDateOnCheque", nullable = false)
    private boolean bTransDateOnCheque;
    @Basic
    @Column(name = "dDateBatchCreated", nullable = true)
    private Date dDateBatchCreated;
    @Basic
    @Column(name = "iAgentBatchCreated", nullable = false)
    private int iAgentBatchCreated;
    @Basic
    @Column(name = "iAgentCheckedOut", nullable = false)
    private int iAgentCheckedOut;
    @Basic
    @Column(name = "bApplySettDisc", nullable = false)
    private boolean bApplySettDisc;
    @Basic
    @Column(name = "bAllowZeroValues", nullable = false)
    private boolean bAllowZeroValues;
    @Basic
    @Column(name = "bARAllowLinkedAccounts", nullable = false)
    private boolean bArAllowLinkedAccounts;
    @Basic
    @Column(name = "bInterBranchBatch", nullable = false)
    private boolean bInterBranchBatch;
    @Basic
    @Column(name = "iBranchLoanAccountID", nullable = true)
    private Integer iBranchLoanAccountId;
    @Basic
    @Column(name = "bOnlyAllowForCurrency", nullable = false)
    private boolean bOnlyAllowForCurrency;
    @Basic
    @Column(name = "dProcessedDate", nullable = true)
    private Date dProcessedDate;
    @Basic
    @Column(name = "bAutoAllocBBForward", nullable = true)
    private Boolean bAutoAllocBbForward;
    @Basic
    @Column(name = "bAutoAllocOpenItem", nullable = false)
    private boolean bAutoAllocOpenItem;
    @Basic
    @Column(name = "bEFTSExport", nullable = false)
    private boolean bEftsExport;
    @Basic
    @Column(name = "_btblCbBatches_iBranchID", nullable = true)
    private Integer btblCbBatchesIBranchId;
    @Basic
    @Column(name = "_btblCbBatches_dCreatedDate", nullable = true)
    private Date btblCbBatchesDCreatedDate;
    @Basic
    @Column(name = "_btblCbBatches_dModifiedDate", nullable = true)
    private Date btblCbBatchesDModifiedDate;
    @Basic
    @Column(name = "_btblCbBatches_iCreatedBranchID", nullable = true)
    private Integer btblCbBatchesICreatedBranchId;
    @Basic
    @Column(name = "_btblCbBatches_iModifiedBranchID", nullable = true)
    private Integer btblCbBatchesIModifiedBranchId;
    @Basic
    @Column(name = "_btblCbBatches_iCreatedAgentID", nullable = true)
    private Integer btblCbBatchesICreatedAgentId;
    @Basic
    @Column(name = "_btblCbBatches_iModifiedAgentID", nullable = true)
    private Integer btblCbBatchesIModifiedAgentId;
    @Basic
    @Column(name = "_btblCbBatches_iChangeSetID", nullable = true)
    private Integer btblCbBatchesIChangeSetId;
    @Basic
    @Column(name = "_btblCbBatches_Checksum", nullable = true)
    private Object btblCbBatchesChecksum;
    @Basic
    @Column(name = "bAutoAllocByReference", nullable = true)
    private Boolean bAutoAllocByReference;
    @Basic
    @Column(name = "xBankAccAttribute", nullable = true)
    private Object xBankAccAttribute;
    @Basic
    @Column(name = "xARAccAttribute", nullable = true)
    private Object xArAccAttribute;
    @Basic
    @Column(name = "xAPAccAttribute", nullable = true)
    private Object xApAccAttribute;
    @Basic
    @Column(name = "xInputTaxAccAttribute", nullable = true)
    private Object xInputTaxAccAttribute;
    @Basic
    @Column(name = "xOutputTaxAccAttribute", nullable = true)
    private Object xOutputTaxAccAttribute;

    public int getIdBatches() {
        return idBatches;
    }

    public void setIdBatches(int idBatches) {
        this.idBatches = idBatches;
    }

    public String getcBatchNo() {
        return cBatchNo;
    }

    public void setcBatchNo(String cBatchNo) {
        this.cBatchNo = cBatchNo;
    }

    public String getcBatchDesc() {
        return cBatchDesc;
    }

    public void setcBatchDesc(String cBatchDesc) {
        this.cBatchDesc = cBatchDesc;
    }

    public boolean isbModuleGl() {
        return bModuleGl;
    }

    public void setbModuleGl(boolean bModuleGl) {
        this.bModuleGl = bModuleGl;
    }

    public boolean isbModuleAr() {
        return bModuleAr;
    }

    public void setbModuleAr(boolean bModuleAr) {
        this.bModuleAr = bModuleAr;
    }

    public boolean isbModuleAp() {
        return bModuleAp;
    }

    public void setbModuleAp(boolean bModuleAp) {
        this.bModuleAp = bModuleAp;
    }

    public Integer getiInputTaxId() {
        return iInputTaxId;
    }

    public void setiInputTaxId(Integer iInputTaxId) {
        this.iInputTaxId = iInputTaxId;
    }

    public Integer getiInputTaxAccId() {
        return iInputTaxAccId;
    }

    public void setiInputTaxAccId(Integer iInputTaxAccId) {
        this.iInputTaxAccId = iInputTaxAccId;
    }

    public Integer getiOutputTaxId() {
        return iOutputTaxId;
    }

    public void setiOutputTaxId(Integer iOutputTaxId) {
        this.iOutputTaxId = iOutputTaxId;
    }

    public Integer getiOutputTaxAccId() {
        return iOutputTaxAccId;
    }

    public void setiOutputTaxAccId(Integer iOutputTaxAccId) {
        this.iOutputTaxAccId = iOutputTaxAccId;
    }

    public boolean isbCalcTax() {
        return bCalcTax;
    }

    public void setbCalcTax(boolean bCalcTax) {
        this.bCalcTax = bCalcTax;
    }

    public Integer getiTrCodeId() {
        return iTrCodeId;
    }

    public void setiTrCodeId(Integer iTrCodeId) {
        this.iTrCodeId = iTrCodeId;
    }

    public boolean isbClearBatch() {
        return bClearBatch;
    }

    public void setbClearBatch(boolean bClearBatch) {
        this.bClearBatch = bClearBatch;
    }

    public Integer getiDateLineOpt() {
        return iDateLineOpt;
    }

    public void setiDateLineOpt(Integer iDateLineOpt) {
        this.iDateLineOpt = iDateLineOpt;
    }

    public Date getdDefDate() {
        return dDefDate;
    }

    public void setdDefDate(Date dDefDate) {
        this.dDefDate = dDefDate;
    }

    public Integer getiRefLineOpt() {
        return iRefLineOpt;
    }

    public void setiRefLineOpt(Integer iRefLineOpt) {
        this.iRefLineOpt = iRefLineOpt;
    }

    public String getcDefRef() {
        return cDefRef;
    }

    public void setcDefRef(String cDefRef) {
        this.cDefRef = cDefRef;
    }

    public Integer getiDescLineOpt() {
        return iDescLineOpt;
    }

    public void setiDescLineOpt(Integer iDescLineOpt) {
        this.iDescLineOpt = iDescLineOpt;
    }

    public String getcDefDesc() {
        return cDefDesc;
    }

    public void setcDefDesc(String cDefDesc) {
        this.cDefDesc = cDefDesc;
    }

    public Integer getiGlBankAccId() {
        return iGlBankAccId;
    }

    public void setiGlBankAccId(Integer iGlBankAccId) {
        this.iGlBankAccId = iGlBankAccId;
    }

    public Integer getiGlarAccId() {
        return iGlarAccId;
    }

    public void setiGlarAccId(Integer iGlarAccId) {
        this.iGlarAccId = iGlarAccId;
    }

    public Integer getiGlapAccId() {
        return iGlapAccId;
    }

    public void setiGlapAccId(Integer iGlapAccId) {
        this.iGlapAccId = iGlapAccId;
    }

    public Integer getiDefModule() {
        return iDefModule;
    }

    public void setiDefModule(Integer iDefModule) {
        this.iDefModule = iDefModule;
    }

    public boolean isbAllowDisc() {
        return bAllowDisc;
    }

    public void setbAllowDisc(boolean bAllowDisc) {
        this.bAllowDisc = bAllowDisc;
    }

    public Integer getiArDiscTrCodeId() {
        return iArDiscTrCodeId;
    }

    public void setiArDiscTrCodeId(Integer iArDiscTrCodeId) {
        this.iArDiscTrCodeId = iArDiscTrCodeId;
    }

    public Integer getiApDiscTrCodeId() {
        return iApDiscTrCodeId;
    }

    public void setiApDiscTrCodeId(Integer iApDiscTrCodeId) {
        this.iApDiscTrCodeId = iApDiscTrCodeId;
    }

    public String getcDiscDesc() {
        return cDiscDesc;
    }

    public void setcDiscDesc(String cDiscDesc) {
        this.cDiscDesc = cDiscDesc;
    }

    public Boolean getbCheckedOut() {
        return bCheckedOut;
    }

    public void setbCheckedOut(Boolean bCheckedOut) {
        this.bCheckedOut = bCheckedOut;
    }

    public Boolean getbDupRefs() {
        return bDupRefs;
    }

    public void setbDupRefs(Boolean bDupRefs) {
        this.bDupRefs = bDupRefs;
    }

    public boolean isbPrintCheque() {
        return bPrintCheque;
    }

    public void setbPrintCheque(boolean bPrintCheque) {
        this.bPrintCheque = bPrintCheque;
    }

    public boolean isbIncludeBankStatement() {
        return bIncludeBankStatement;
    }

    public void setbIncludeBankStatement(boolean bIncludeBankStatement) {
        this.bIncludeBankStatement = bIncludeBankStatement;
    }

    public Integer getiMaxRecur() {
        return iMaxRecur;
    }

    public void setiMaxRecur(Integer iMaxRecur) {
        this.iMaxRecur = iMaxRecur;
    }

    public Integer getiBatchPosted() {
        return iBatchPosted;
    }

    public void setiBatchPosted(Integer iBatchPosted) {
        this.iBatchPosted = iBatchPosted;
    }

    public String getcBatchRef() {
        return cBatchRef;
    }

    public void setcBatchRef(String cBatchRef) {
        this.cBatchRef = cBatchRef;
    }

    public Double getfValidationTotDeposits() {
        return fValidationTotDeposits;
    }

    public void setfValidationTotDeposits(Double fValidationTotDeposits) {
        this.fValidationTotDeposits = fValidationTotDeposits;
    }

    public Double getfValidationTotPayments() {
        return fValidationTotPayments;
    }

    public void setfValidationTotPayments(Double fValidationTotPayments) {
        this.fValidationTotPayments = fValidationTotPayments;
    }

    public Integer getiCurrencyId() {
        return iCurrencyId;
    }

    public void setiCurrencyId(Integer iCurrencyId) {
        this.iCurrencyId = iCurrencyId;
    }

    public Boolean getbPromptGlobalChanges() {
        return bPromptGlobalChanges;
    }

    public void setbPromptGlobalChanges(Boolean bPromptGlobalChanges) {
        this.bPromptGlobalChanges = bPromptGlobalChanges;
    }

    public boolean isbTransDateOnCheque() {
        return bTransDateOnCheque;
    }

    public void setbTransDateOnCheque(boolean bTransDateOnCheque) {
        this.bTransDateOnCheque = bTransDateOnCheque;
    }

    public Date getdDateBatchCreated() {
        return dDateBatchCreated;
    }

    public void setdDateBatchCreated(Date dDateBatchCreated) {
        this.dDateBatchCreated = dDateBatchCreated;
    }

    public int getiAgentBatchCreated() {
        return iAgentBatchCreated;
    }

    public void setiAgentBatchCreated(int iAgentBatchCreated) {
        this.iAgentBatchCreated = iAgentBatchCreated;
    }

    public int getiAgentCheckedOut() {
        return iAgentCheckedOut;
    }

    public void setiAgentCheckedOut(int iAgentCheckedOut) {
        this.iAgentCheckedOut = iAgentCheckedOut;
    }

    public boolean isbApplySettDisc() {
        return bApplySettDisc;
    }

    public void setbApplySettDisc(boolean bApplySettDisc) {
        this.bApplySettDisc = bApplySettDisc;
    }

    public boolean isbAllowZeroValues() {
        return bAllowZeroValues;
    }

    public void setbAllowZeroValues(boolean bAllowZeroValues) {
        this.bAllowZeroValues = bAllowZeroValues;
    }

    public boolean isbArAllowLinkedAccounts() {
        return bArAllowLinkedAccounts;
    }

    public void setbArAllowLinkedAccounts(boolean bArAllowLinkedAccounts) {
        this.bArAllowLinkedAccounts = bArAllowLinkedAccounts;
    }

    public boolean isbInterBranchBatch() {
        return bInterBranchBatch;
    }

    public void setbInterBranchBatch(boolean bInterBranchBatch) {
        this.bInterBranchBatch = bInterBranchBatch;
    }

    public Integer getiBranchLoanAccountId() {
        return iBranchLoanAccountId;
    }

    public void setiBranchLoanAccountId(Integer iBranchLoanAccountId) {
        this.iBranchLoanAccountId = iBranchLoanAccountId;
    }

    public boolean isbOnlyAllowForCurrency() {
        return bOnlyAllowForCurrency;
    }

    public void setbOnlyAllowForCurrency(boolean bOnlyAllowForCurrency) {
        this.bOnlyAllowForCurrency = bOnlyAllowForCurrency;
    }

    public Date getdProcessedDate() {
        return dProcessedDate;
    }

    public void setdProcessedDate(Date dProcessedDate) {
        this.dProcessedDate = dProcessedDate;
    }

    public Boolean getbAutoAllocBbForward() {
        return bAutoAllocBbForward;
    }

    public void setbAutoAllocBbForward(Boolean bAutoAllocBbForward) {
        this.bAutoAllocBbForward = bAutoAllocBbForward;
    }

    public boolean isbAutoAllocOpenItem() {
        return bAutoAllocOpenItem;
    }

    public void setbAutoAllocOpenItem(boolean bAutoAllocOpenItem) {
        this.bAutoAllocOpenItem = bAutoAllocOpenItem;
    }

    public boolean isbEftsExport() {
        return bEftsExport;
    }

    public void setbEftsExport(boolean bEftsExport) {
        this.bEftsExport = bEftsExport;
    }

    public Integer getBtblCbBatchesIBranchId() {
        return btblCbBatchesIBranchId;
    }

    public void setBtblCbBatchesIBranchId(Integer btblCbBatchesIBranchId) {
        this.btblCbBatchesIBranchId = btblCbBatchesIBranchId;
    }

    public Date getBtblCbBatchesDCreatedDate() {
        return btblCbBatchesDCreatedDate;
    }

    public void setBtblCbBatchesDCreatedDate(Date btblCbBatchesDCreatedDate) {
        this.btblCbBatchesDCreatedDate = btblCbBatchesDCreatedDate;
    }

    public Date getBtblCbBatchesDModifiedDate() {
        return btblCbBatchesDModifiedDate;
    }

    public void setBtblCbBatchesDModifiedDate(Date btblCbBatchesDModifiedDate) {
        this.btblCbBatchesDModifiedDate = btblCbBatchesDModifiedDate;
    }

    public Integer getBtblCbBatchesICreatedBranchId() {
        return btblCbBatchesICreatedBranchId;
    }

    public void setBtblCbBatchesICreatedBranchId(Integer btblCbBatchesICreatedBranchId) {
        this.btblCbBatchesICreatedBranchId = btblCbBatchesICreatedBranchId;
    }

    public Integer getBtblCbBatchesIModifiedBranchId() {
        return btblCbBatchesIModifiedBranchId;
    }

    public void setBtblCbBatchesIModifiedBranchId(Integer btblCbBatchesIModifiedBranchId) {
        this.btblCbBatchesIModifiedBranchId = btblCbBatchesIModifiedBranchId;
    }

    public Integer getBtblCbBatchesICreatedAgentId() {
        return btblCbBatchesICreatedAgentId;
    }

    public void setBtblCbBatchesICreatedAgentId(Integer btblCbBatchesICreatedAgentId) {
        this.btblCbBatchesICreatedAgentId = btblCbBatchesICreatedAgentId;
    }

    public Integer getBtblCbBatchesIModifiedAgentId() {
        return btblCbBatchesIModifiedAgentId;
    }

    public void setBtblCbBatchesIModifiedAgentId(Integer btblCbBatchesIModifiedAgentId) {
        this.btblCbBatchesIModifiedAgentId = btblCbBatchesIModifiedAgentId;
    }

    public Integer getBtblCbBatchesIChangeSetId() {
        return btblCbBatchesIChangeSetId;
    }

    public void setBtblCbBatchesIChangeSetId(Integer btblCbBatchesIChangeSetId) {
        this.btblCbBatchesIChangeSetId = btblCbBatchesIChangeSetId;
    }

    public Object getBtblCbBatchesChecksum() {
        return btblCbBatchesChecksum;
    }

    public void setBtblCbBatchesChecksum(Object btblCbBatchesChecksum) {
        this.btblCbBatchesChecksum = btblCbBatchesChecksum;
    }

    public Boolean getbAutoAllocByReference() {
        return bAutoAllocByReference;
    }

    public void setbAutoAllocByReference(Boolean bAutoAllocByReference) {
        this.bAutoAllocByReference = bAutoAllocByReference;
    }

    public Object getxBankAccAttribute() {
        return xBankAccAttribute;
    }

    public void setxBankAccAttribute(Object xBankAccAttribute) {
        this.xBankAccAttribute = xBankAccAttribute;
    }

    public Object getxArAccAttribute() {
        return xArAccAttribute;
    }

    public void setxArAccAttribute(Object xArAccAttribute) {
        this.xArAccAttribute = xArAccAttribute;
    }

    public Object getxApAccAttribute() {
        return xApAccAttribute;
    }

    public void setxApAccAttribute(Object xApAccAttribute) {
        this.xApAccAttribute = xApAccAttribute;
    }

    public Object getxInputTaxAccAttribute() {
        return xInputTaxAccAttribute;
    }

    public void setxInputTaxAccAttribute(Object xInputTaxAccAttribute) {
        this.xInputTaxAccAttribute = xInputTaxAccAttribute;
    }

    public Object getxOutputTaxAccAttribute() {
        return xOutputTaxAccAttribute;
    }

    public void setxOutputTaxAccAttribute(Object xOutputTaxAccAttribute) {
        this.xOutputTaxAccAttribute = xOutputTaxAccAttribute;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SESBtblCbBatchesEntity that = (SESBtblCbBatchesEntity) o;
        return idBatches == that.idBatches && bModuleGl == that.bModuleGl && bModuleAr == that.bModuleAr && bModuleAp == that.bModuleAp && bCalcTax == that.bCalcTax && bClearBatch == that.bClearBatch && bAllowDisc == that.bAllowDisc && bPrintCheque == that.bPrintCheque && bIncludeBankStatement == that.bIncludeBankStatement && bTransDateOnCheque == that.bTransDateOnCheque && iAgentBatchCreated == that.iAgentBatchCreated && iAgentCheckedOut == that.iAgentCheckedOut && bApplySettDisc == that.bApplySettDisc && bAllowZeroValues == that.bAllowZeroValues && bArAllowLinkedAccounts == that.bArAllowLinkedAccounts && bInterBranchBatch == that.bInterBranchBatch && bOnlyAllowForCurrency == that.bOnlyAllowForCurrency && bAutoAllocOpenItem == that.bAutoAllocOpenItem && bEftsExport == that.bEftsExport && Objects.equals(cBatchNo, that.cBatchNo) && Objects.equals(cBatchDesc, that.cBatchDesc) && Objects.equals(iInputTaxId, that.iInputTaxId) && Objects.equals(iInputTaxAccId, that.iInputTaxAccId) && Objects.equals(iOutputTaxId, that.iOutputTaxId) && Objects.equals(iOutputTaxAccId, that.iOutputTaxAccId) && Objects.equals(iTrCodeId, that.iTrCodeId) && Objects.equals(iDateLineOpt, that.iDateLineOpt) && Objects.equals(dDefDate, that.dDefDate) && Objects.equals(iRefLineOpt, that.iRefLineOpt) && Objects.equals(cDefRef, that.cDefRef) && Objects.equals(iDescLineOpt, that.iDescLineOpt) && Objects.equals(cDefDesc, that.cDefDesc) && Objects.equals(iGlBankAccId, that.iGlBankAccId) && Objects.equals(iGlarAccId, that.iGlarAccId) && Objects.equals(iGlapAccId, that.iGlapAccId) && Objects.equals(iDefModule, that.iDefModule) && Objects.equals(iArDiscTrCodeId, that.iArDiscTrCodeId) && Objects.equals(iApDiscTrCodeId, that.iApDiscTrCodeId) && Objects.equals(cDiscDesc, that.cDiscDesc) && Objects.equals(bCheckedOut, that.bCheckedOut) && Objects.equals(bDupRefs, that.bDupRefs) && Objects.equals(iMaxRecur, that.iMaxRecur) && Objects.equals(iBatchPosted, that.iBatchPosted) && Objects.equals(cBatchRef, that.cBatchRef) && Objects.equals(fValidationTotDeposits, that.fValidationTotDeposits) && Objects.equals(fValidationTotPayments, that.fValidationTotPayments) && Objects.equals(iCurrencyId, that.iCurrencyId) && Objects.equals(bPromptGlobalChanges, that.bPromptGlobalChanges) && Objects.equals(dDateBatchCreated, that.dDateBatchCreated) && Objects.equals(iBranchLoanAccountId, that.iBranchLoanAccountId) && Objects.equals(dProcessedDate, that.dProcessedDate) && Objects.equals(bAutoAllocBbForward, that.bAutoAllocBbForward) && Objects.equals(btblCbBatchesIBranchId, that.btblCbBatchesIBranchId) && Objects.equals(btblCbBatchesDCreatedDate, that.btblCbBatchesDCreatedDate) && Objects.equals(btblCbBatchesDModifiedDate, that.btblCbBatchesDModifiedDate) && Objects.equals(btblCbBatchesICreatedBranchId, that.btblCbBatchesICreatedBranchId) && Objects.equals(btblCbBatchesIModifiedBranchId, that.btblCbBatchesIModifiedBranchId) && Objects.equals(btblCbBatchesICreatedAgentId, that.btblCbBatchesICreatedAgentId) && Objects.equals(btblCbBatchesIModifiedAgentId, that.btblCbBatchesIModifiedAgentId) && Objects.equals(btblCbBatchesIChangeSetId, that.btblCbBatchesIChangeSetId) && Objects.equals(btblCbBatchesChecksum, that.btblCbBatchesChecksum) && Objects.equals(bAutoAllocByReference, that.bAutoAllocByReference) && Objects.equals(xBankAccAttribute, that.xBankAccAttribute) && Objects.equals(xArAccAttribute, that.xArAccAttribute) && Objects.equals(xApAccAttribute, that.xApAccAttribute) && Objects.equals(xInputTaxAccAttribute, that.xInputTaxAccAttribute) && Objects.equals(xOutputTaxAccAttribute, that.xOutputTaxAccAttribute);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idBatches, cBatchNo, cBatchDesc, bModuleGl, bModuleAr, bModuleAp, iInputTaxId, iInputTaxAccId, iOutputTaxId, iOutputTaxAccId, bCalcTax, iTrCodeId, bClearBatch, iDateLineOpt, dDefDate, iRefLineOpt, cDefRef, iDescLineOpt, cDefDesc, iGlBankAccId, iGlarAccId, iGlapAccId, iDefModule, bAllowDisc, iArDiscTrCodeId, iApDiscTrCodeId, cDiscDesc, bCheckedOut, bDupRefs, bPrintCheque, bIncludeBankStatement, iMaxRecur, iBatchPosted, cBatchRef, fValidationTotDeposits, fValidationTotPayments, iCurrencyId, bPromptGlobalChanges, bTransDateOnCheque, dDateBatchCreated, iAgentBatchCreated, iAgentCheckedOut, bApplySettDisc, bAllowZeroValues, bArAllowLinkedAccounts, bInterBranchBatch, iBranchLoanAccountId, bOnlyAllowForCurrency, dProcessedDate, bAutoAllocBbForward, bAutoAllocOpenItem, bEftsExport, btblCbBatchesIBranchId, btblCbBatchesDCreatedDate, btblCbBatchesDModifiedDate, btblCbBatchesICreatedBranchId, btblCbBatchesIModifiedBranchId, btblCbBatchesICreatedAgentId, btblCbBatchesIModifiedAgentId, btblCbBatchesIChangeSetId, btblCbBatchesChecksum, bAutoAllocByReference, xBankAccAttribute, xArAccAttribute, xApAccAttribute, xInputTaxAccAttribute, xOutputTaxAccAttribute);
    }
}
