package com.sageeczservice.entity.mssql_entity.gltransac;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.Objects;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "PostGL", schema = "dbo", catalog = "ECZ 2023 Test2")
public class SESPostGlEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "AutoIdx", nullable = false)
    private long autoIdx;
    @Basic
    @Column(name = "TxDate", nullable = true)
    private Date txDate;
    @Basic
    @Column(name = "Id", nullable = false, length = 5)
    private String id;
    @Basic
    @Column(name = "AccountLink", nullable = true)
    private Integer accountLink;
    @Basic
    @Column(name = "TrCodeID", nullable = true)
    private Integer trCodeId;
    @Basic
    @Column(name = "Debit", nullable = true, precision = 0)
    private Double debit;
    @Basic
    @Column(name = "Credit", nullable = true, precision = 0)
    private Double credit;
    @Basic
    @Column(name = "iCurrencyID", nullable = true)
    private Integer iCurrencyId;
    @Basic
    @Column(name = "fExchangeRate", nullable = true, precision = 0)
    private Double fExchangeRate;
    @Basic
    @Column(name = "fForeignDebit", nullable = true, precision = 0)
    private Double fForeignDebit;
    @Basic
    @Column(name = "fForeignCredit", nullable = true, precision = 0)
    private Double fForeignCredit;
    @Basic
    @Column(name = "Description", nullable = true, length = 100)
    private String description;
    @Basic
    @Column(name = "TaxTypeID", nullable = true)
    private Integer taxTypeId;
    @Basic
    @Column(name = "Reference", nullable = true, length = 50)
    private String reference;
    @Basic
    @Column(name = "Order_No", nullable = true, length = 50)
    private String orderNo;
    @Basic
    @Column(name = "ExtOrderNum", nullable = true, length = 50)
    private String extOrderNum;
    @Basic
    @Column(name = "cAuditNumber", nullable = true, length = 50)
    private String cAuditNumber;
    @Basic
    @Column(name = "Tax_Amount", nullable = true, precision = 0)
    private Double taxAmount;
    @Basic
    @Column(name = "fForeignTax", nullable = true, precision = 0)
    private Double fForeignTax;
    @Basic
    @Column(name = "Project", nullable = true)
    private Integer project;
    @Basic
    @Column(name = "Period", nullable = true)
    private Integer period;
    @Basic
    @Column(name = "DrCrAccount", nullable = true)
    private Integer drCrAccount;
    @Basic
    @Column(name = "JobCodeLink", nullable = true)
    private Integer jobCodeLink;
    @Basic
    @Column(name = "CRCCheck", nullable = true, precision = 0)
    private Double crcCheck;
    @Basic
    @Column(name = "DTStamp", nullable = true)
    private Date dtStamp;
    @Basic
    @Column(name = "UserName", nullable = true, length = 50)
    private String userName;
    @Basic
    @Column(name = "iTaxPeriodID", nullable = true)
    private Integer iTaxPeriodId;
    @Basic
    @Column(name = "cPayeeName", nullable = true, length = 100)
    private String cPayeeName;
    @Basic
    @Column(name = "bPrintCheque", nullable = false)
    private boolean bPrintCheque;
    @Basic
    @Column(name = "cReference2", nullable = true, length = 50)
    private String cReference2;
    @Basic
    @Column(name = "RepID", nullable = true)
    private Integer repId;
    @Basic
    @Column(name = "fJCRepCost", nullable = true, precision = 0)
    private Double fJcRepCost;
    @Basic
    @Column(name = "iMFPID", nullable = true)
    private Integer iMfpid;
    @Basic
    @Column(name = "bIsJCDocLine", nullable = false)
    private boolean bIsJcDocLine;
    @Basic
    @Column(name = "bIsSTGLDocLine", nullable = false)
    private boolean bIsStglDocLine;
    @Basic
    @Column(name = "iInvLineID", nullable = false)
    private long iInvLineId;
    @Basic
    @Column(name = "iTxBranchID", nullable = true)
    private Integer iTxBranchId;
    @Basic
    @Column(name = "cBankRef", nullable = true, length = 20)
    private String cBankRef;
    @Basic
    @Column(name = "bPBTPaid", nullable = false)
    private boolean bPbtPaid;
    @Basic
    @Column(name = "iGLTaxAccountID", nullable = true)
    private Integer iGlTaxAccountId;
    @Basic
    @Column(name = "bReconciled", nullable = false)
    private boolean bReconciled;
    @Basic
    @Column(name = "PostGL_iBranchID", nullable = true)
    private Integer postGlIBranchId;
    @Basic
    @Column(name = "PostGL_dCreatedDate", nullable = true)
    private Date postGlDCreatedDate;
    @Basic
    @Column(name = "PostGL_dModifiedDate", nullable = true)
    private Date postGlDModifiedDate;
    @Basic
    @Column(name = "PostGL_iCreatedBranchID", nullable = true)
    private Integer postGlICreatedBranchId;
    @Basic
    @Column(name = "PostGL_iModifiedBranchID", nullable = true)
    private Integer postGlIModifiedBranchId;
    @Basic
    @Column(name = "PostGL_iCreatedAgentID", nullable = true)
    private Integer postGlICreatedAgentId;
    @Basic
    @Column(name = "PostGL_iModifiedAgentID", nullable = true)
    private Integer postGlIModifiedAgentId;
    @Basic
    @Column(name = "PostGL_iChangeSetID", nullable = true)
    private Integer postGlIChangeSetId;
    @Basic
    @Column(name = "PostGL_Checksum", nullable = true)
    private Object postGlChecksum;
    @Basic
    @Column(name = "iImportDeclarationID", nullable = true)
    private Integer iImportDeclarationId;
    @Basic
    @Column(name = "xAttribute", nullable = true)
    private Object xAttribute;
    @Basic
    @Column(name = "iMajorIndustryCodeID", nullable = true)
    private Integer iMajorIndustryCodeId;
    @Basic
    @Column(name = "cHash", nullable = true, length = 200)
    private String cHash;
    @Basic
    @Column(name = "iKeyVersion", nullable = true)
    private Integer iKeyVersion;

    public long getAutoIdx() {
        return autoIdx;
    }

    public void setAutoIdx(long autoIdx) {
        this.autoIdx = autoIdx;
    }

    public Date getTxDate() {
        return txDate;
    }

    public void setTxDate(Date txDate) {
        this.txDate = txDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getAccountLink() {
        return accountLink;
    }

    public void setAccountLink(Integer accountLink) {
        this.accountLink = accountLink;
    }

    public Integer getTrCodeId() {
        return trCodeId;
    }

    public void setTrCodeId(Integer trCodeId) {
        this.trCodeId = trCodeId;
    }

    public Double getDebit() {
        return debit;
    }

    public void setDebit(Double debit) {
        this.debit = debit;
    }

    public Double getCredit() {
        return credit;
    }

    public void setCredit(Double credit) {
        this.credit = credit;
    }

    public Integer getiCurrencyId() {
        return iCurrencyId;
    }

    public void setiCurrencyId(Integer iCurrencyId) {
        this.iCurrencyId = iCurrencyId;
    }

    public Double getfExchangeRate() {
        return fExchangeRate;
    }

    public void setfExchangeRate(Double fExchangeRate) {
        this.fExchangeRate = fExchangeRate;
    }

    public Double getfForeignDebit() {
        return fForeignDebit;
    }

    public void setfForeignDebit(Double fForeignDebit) {
        this.fForeignDebit = fForeignDebit;
    }

    public Double getfForeignCredit() {
        return fForeignCredit;
    }

    public void setfForeignCredit(Double fForeignCredit) {
        this.fForeignCredit = fForeignCredit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getTaxTypeId() {
        return taxTypeId;
    }

    public void setTaxTypeId(Integer taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getExtOrderNum() {
        return extOrderNum;
    }

    public void setExtOrderNum(String extOrderNum) {
        this.extOrderNum = extOrderNum;
    }

    public String getcAuditNumber() {
        return cAuditNumber;
    }

    public void setcAuditNumber(String cAuditNumber) {
        this.cAuditNumber = cAuditNumber;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getfForeignTax() {
        return fForeignTax;
    }

    public void setfForeignTax(Double fForeignTax) {
        this.fForeignTax = fForeignTax;
    }

    public Integer getProject() {
        return project;
    }

    public void setProject(Integer project) {
        this.project = project;
    }

    public Integer getPeriod() {
        return period;
    }

    public void setPeriod(Integer period) {
        this.period = period;
    }

    public Integer getDrCrAccount() {
        return drCrAccount;
    }

    public void setDrCrAccount(Integer drCrAccount) {
        this.drCrAccount = drCrAccount;
    }

    public Integer getJobCodeLink() {
        return jobCodeLink;
    }

    public void setJobCodeLink(Integer jobCodeLink) {
        this.jobCodeLink = jobCodeLink;
    }

    public Double getCrcCheck() {
        return crcCheck;
    }

    public void setCrcCheck(Double crcCheck) {
        this.crcCheck = crcCheck;
    }

    public Date getDtStamp() {
        return dtStamp;
    }

    public void setDtStamp(Date dtStamp) {
        this.dtStamp = dtStamp;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Integer getiTaxPeriodId() {
        return iTaxPeriodId;
    }

    public void setiTaxPeriodId(Integer iTaxPeriodId) {
        this.iTaxPeriodId = iTaxPeriodId;
    }

    public String getcPayeeName() {
        return cPayeeName;
    }

    public void setcPayeeName(String cPayeeName) {
        this.cPayeeName = cPayeeName;
    }

    public boolean isbPrintCheque() {
        return bPrintCheque;
    }

    public void setbPrintCheque(boolean bPrintCheque) {
        this.bPrintCheque = bPrintCheque;
    }

    public String getcReference2() {
        return cReference2;
    }

    public void setcReference2(String cReference2) {
        this.cReference2 = cReference2;
    }

    public Integer getRepId() {
        return repId;
    }

    public void setRepId(Integer repId) {
        this.repId = repId;
    }

    public Double getfJcRepCost() {
        return fJcRepCost;
    }

    public void setfJcRepCost(Double fJcRepCost) {
        this.fJcRepCost = fJcRepCost;
    }

    public Integer getiMfpid() {
        return iMfpid;
    }

    public void setiMfpid(Integer iMfpid) {
        this.iMfpid = iMfpid;
    }

    public boolean isbIsJcDocLine() {
        return bIsJcDocLine;
    }

    public void setbIsJcDocLine(boolean bIsJcDocLine) {
        this.bIsJcDocLine = bIsJcDocLine;
    }

    public boolean isbIsStglDocLine() {
        return bIsStglDocLine;
    }

    public void setbIsStglDocLine(boolean bIsStglDocLine) {
        this.bIsStglDocLine = bIsStglDocLine;
    }

    public long getiInvLineId() {
        return iInvLineId;
    }

    public void setiInvLineId(long iInvLineId) {
        this.iInvLineId = iInvLineId;
    }

    public Integer getiTxBranchId() {
        return iTxBranchId;
    }

    public void setiTxBranchId(Integer iTxBranchId) {
        this.iTxBranchId = iTxBranchId;
    }

    public String getcBankRef() {
        return cBankRef;
    }

    public void setcBankRef(String cBankRef) {
        this.cBankRef = cBankRef;
    }

    public boolean isbPbtPaid() {
        return bPbtPaid;
    }

    public void setbPbtPaid(boolean bPbtPaid) {
        this.bPbtPaid = bPbtPaid;
    }

    public Integer getiGlTaxAccountId() {
        return iGlTaxAccountId;
    }

    public void setiGlTaxAccountId(Integer iGlTaxAccountId) {
        this.iGlTaxAccountId = iGlTaxAccountId;
    }

    public boolean isbReconciled() {
        return bReconciled;
    }

    public void setbReconciled(boolean bReconciled) {
        this.bReconciled = bReconciled;
    }

    public Integer getPostGlIBranchId() {
        return postGlIBranchId;
    }

    public void setPostGlIBranchId(Integer postGlIBranchId) {
        this.postGlIBranchId = postGlIBranchId;
    }

    public Date getPostGlDCreatedDate() {
        return postGlDCreatedDate;
    }

    public void setPostGlDCreatedDate(Date postGlDCreatedDate) {
        this.postGlDCreatedDate = postGlDCreatedDate;
    }

    public Date getPostGlDModifiedDate() {
        return postGlDModifiedDate;
    }

    public void setPostGlDModifiedDate(Date postGlDModifiedDate) {
        this.postGlDModifiedDate = postGlDModifiedDate;
    }

    public Integer getPostGlICreatedBranchId() {
        return postGlICreatedBranchId;
    }

    public void setPostGlICreatedBranchId(Integer postGlICreatedBranchId) {
        this.postGlICreatedBranchId = postGlICreatedBranchId;
    }

    public Integer getPostGlIModifiedBranchId() {
        return postGlIModifiedBranchId;
    }

    public void setPostGlIModifiedBranchId(Integer postGlIModifiedBranchId) {
        this.postGlIModifiedBranchId = postGlIModifiedBranchId;
    }

    public Integer getPostGlICreatedAgentId() {
        return postGlICreatedAgentId;
    }

    public void setPostGlICreatedAgentId(Integer postGlICreatedAgentId) {
        this.postGlICreatedAgentId = postGlICreatedAgentId;
    }

    public Integer getPostGlIModifiedAgentId() {
        return postGlIModifiedAgentId;
    }

    public void setPostGlIModifiedAgentId(Integer postGlIModifiedAgentId) {
        this.postGlIModifiedAgentId = postGlIModifiedAgentId;
    }

    public Integer getPostGlIChangeSetId() {
        return postGlIChangeSetId;
    }

    public void setPostGlIChangeSetId(Integer postGlIChangeSetId) {
        this.postGlIChangeSetId = postGlIChangeSetId;
    }

    public Object getPostGlChecksum() {
        return postGlChecksum;
    }

    public void setPostGlChecksum(Object postGlChecksum) {
        this.postGlChecksum = postGlChecksum;
    }

    public Integer getiImportDeclarationId() {
        return iImportDeclarationId;
    }

    public void setiImportDeclarationId(Integer iImportDeclarationId) {
        this.iImportDeclarationId = iImportDeclarationId;
    }

    public Object getxAttribute() {
        return xAttribute;
    }

    public void setxAttribute(Object xAttribute) {
        this.xAttribute = xAttribute;
    }

    public Integer getiMajorIndustryCodeId() {
        return iMajorIndustryCodeId;
    }

    public void setiMajorIndustryCodeId(Integer iMajorIndustryCodeId) {
        this.iMajorIndustryCodeId = iMajorIndustryCodeId;
    }

    public String getcHash() {
        return cHash;
    }

    public void setcHash(String cHash) {
        this.cHash = cHash;
    }

    public Integer getiKeyVersion() {
        return iKeyVersion;
    }

    public void setiKeyVersion(Integer iKeyVersion) {
        this.iKeyVersion = iKeyVersion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SESPostGlEntity that = (SESPostGlEntity) o;
        return autoIdx == that.autoIdx && bPrintCheque == that.bPrintCheque && bIsJcDocLine == that.bIsJcDocLine && bIsStglDocLine == that.bIsStglDocLine && iInvLineId == that.iInvLineId && bPbtPaid == that.bPbtPaid && bReconciled == that.bReconciled && Objects.equals(txDate, that.txDate) && Objects.equals(id, that.id) && Objects.equals(accountLink, that.accountLink) && Objects.equals(trCodeId, that.trCodeId) && Objects.equals(debit, that.debit) && Objects.equals(credit, that.credit) && Objects.equals(iCurrencyId, that.iCurrencyId) && Objects.equals(fExchangeRate, that.fExchangeRate) && Objects.equals(fForeignDebit, that.fForeignDebit) && Objects.equals(fForeignCredit, that.fForeignCredit) && Objects.equals(description, that.description) && Objects.equals(taxTypeId, that.taxTypeId) && Objects.equals(reference, that.reference) && Objects.equals(orderNo, that.orderNo) && Objects.equals(extOrderNum, that.extOrderNum) && Objects.equals(cAuditNumber, that.cAuditNumber) && Objects.equals(taxAmount, that.taxAmount) && Objects.equals(fForeignTax, that.fForeignTax) && Objects.equals(project, that.project) && Objects.equals(period, that.period) && Objects.equals(drCrAccount, that.drCrAccount) && Objects.equals(jobCodeLink, that.jobCodeLink) && Objects.equals(crcCheck, that.crcCheck) && Objects.equals(dtStamp, that.dtStamp) && Objects.equals(userName, that.userName) && Objects.equals(iTaxPeriodId, that.iTaxPeriodId) && Objects.equals(cPayeeName, that.cPayeeName) && Objects.equals(cReference2, that.cReference2) && Objects.equals(repId, that.repId) && Objects.equals(fJcRepCost, that.fJcRepCost) && Objects.equals(iMfpid, that.iMfpid) && Objects.equals(iTxBranchId, that.iTxBranchId) && Objects.equals(cBankRef, that.cBankRef) && Objects.equals(iGlTaxAccountId, that.iGlTaxAccountId) && Objects.equals(postGlIBranchId, that.postGlIBranchId) && Objects.equals(postGlDCreatedDate, that.postGlDCreatedDate) && Objects.equals(postGlDModifiedDate, that.postGlDModifiedDate) && Objects.equals(postGlICreatedBranchId, that.postGlICreatedBranchId) && Objects.equals(postGlIModifiedBranchId, that.postGlIModifiedBranchId) && Objects.equals(postGlICreatedAgentId, that.postGlICreatedAgentId) && Objects.equals(postGlIModifiedAgentId, that.postGlIModifiedAgentId) && Objects.equals(postGlIChangeSetId, that.postGlIChangeSetId) && Objects.equals(postGlChecksum, that.postGlChecksum) && Objects.equals(iImportDeclarationId, that.iImportDeclarationId) && Objects.equals(xAttribute, that.xAttribute) && Objects.equals(iMajorIndustryCodeId, that.iMajorIndustryCodeId) && Objects.equals(cHash, that.cHash) && Objects.equals(iKeyVersion, that.iKeyVersion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(autoIdx, txDate, id, accountLink, trCodeId, debit, credit, iCurrencyId, fExchangeRate, fForeignDebit, fForeignCredit, description, taxTypeId, reference, orderNo, extOrderNum, cAuditNumber, taxAmount, fForeignTax, project, period, drCrAccount, jobCodeLink, crcCheck, dtStamp, userName, iTaxPeriodId, cPayeeName, bPrintCheque, cReference2, repId, fJcRepCost, iMfpid, bIsJcDocLine, bIsStglDocLine, iInvLineId, iTxBranchId, cBankRef, bPbtPaid, iGlTaxAccountId, bReconciled, postGlIBranchId, postGlDCreatedDate, postGlDModifiedDate, postGlICreatedBranchId, postGlIModifiedBranchId, postGlICreatedAgentId, postGlIModifiedAgentId, postGlIChangeSetId, postGlChecksum, iImportDeclarationId, xAttribute, iMajorIndustryCodeId, cHash, iKeyVersion);
    }
}
