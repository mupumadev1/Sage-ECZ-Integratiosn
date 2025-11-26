package com.sageeczservice.entity.mssql_entity.cb_batch;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.Objects;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "_btblCbBatchLines", schema = "dbo", catalog = "ECZ 2023 Test2")
public class SESBtblCbBatchLinesEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "idBatchLines", nullable = false)
    private int idBatchLines;
    @Basic
    @Column(name = "iBatchesID", nullable = false)
    private int iBatchesId;
    @Basic
    @Column(name = "iSplitType", nullable = true)
    private Integer iSplitType;
    @Basic
    @Column(name = "iSplitGroup", nullable = true)
    private Integer iSplitGroup;
    @Basic
    @Column(name = "dTxDate", nullable = false)
    private Date dTxDate;
    @Basic
    @Column(name = "iModule", nullable = false)
    private int iModule;
    @Basic
    @Column(name = "iAccountID", nullable = false)
    private int iAccountId;
    @Basic
    @Column(name = "cDescription", nullable = true, length = 100)
    private String cDescription;
    @Basic
    @Column(name = "cReference", nullable = true, length = 50)
    private String cReference;
    @Basic
    @Column(name = "fDebit", nullable = true, precision = 0)
    private Double fDebit;
    @Basic
    @Column(name = "fCredit", nullable = true, precision = 0)
    private Double fCredit;
    @Basic
    @Column(name = "bReconcile", nullable = false)
    private boolean bReconcile;
    @Basic
    @Column(name = "fTaxAmount", nullable = true, precision = 0)
    private Double fTaxAmount;
    @Basic
    @Column(name = "iTaxTypeID", nullable = true)
    private Integer iTaxTypeId;
    @Basic
    @Column(name = "iTaxAccountID", nullable = true)
    private Integer iTaxAccountId;
    @Basic
    @Column(name = "iProjectID", nullable = true)
    private Integer iProjectId;
    @Basic
    @Column(name = "bPostDated", nullable = false)
    private boolean bPostDated;
    @Basic
    @Column(name = "fDiscPerc", nullable = true, precision = 0)
    private Double fDiscPerc;
    @Basic
    @Column(name = "iDiscTrCodeID", nullable = true)
    private Integer iDiscTrCodeId;
    @Basic
    @Column(name = "cDiscDesc", nullable = true, length = 35)
    private String cDiscDesc;
    @Basic
    @Column(name = "iDiscTaxTypeID", nullable = true)
    private Integer iDiscTaxTypeId;
    @Basic
    @Column(name = "iDiscTaxAccID", nullable = true)
    private Integer iDiscTaxAccId;
    @Basic
    @Column(name = "fDiscTaxAmount", nullable = true, precision = 0)
    private Double fDiscTaxAmount;
    @Basic
    @Column(name = "cPayeeName", nullable = true, length = 100)
    private String cPayeeName;
    @Basic
    @Column(name = "bPrintCheque", nullable = false)
    private boolean bPrintCheque;
    @Basic
    @Column(name = "bChequePrinted", nullable = false)
    private boolean bChequePrinted;
    @Basic
    @Column(name = "iRepID", nullable = true)
    private Integer iRepId;
    @Basic
    @Column(name = "fExchangeRate", nullable = true, precision = 0)
    private Double fExchangeRate;
    @Basic
    @Column(name = "fDebitForeign", nullable = true, precision = 0)
    private Double fDebitForeign;
    @Basic
    @Column(name = "fCreditForeign", nullable = true, precision = 0)
    private Double fCreditForeign;
    @Basic
    @Column(name = "fTaxAmountForeign", nullable = true, precision = 0)
    private Double fTaxAmountForeign;
    @Basic
    @Column(name = "fDiscTaxAmountForeign", nullable = true, precision = 0)
    private Double fDiscTaxAmountForeign;
    @Basic
    @Column(name = "iCBBatchLinesReconID", nullable = true)
    private Integer iCbBatchLinesReconId;
    @Basic
    @Column(name = "fFCAccountAmount", nullable = false, precision = 0)
    private double fFcAccountAmount;
    @Basic
    @Column(name = "fFCAccountExchange", nullable = false, precision = 0)
    private double fFcAccountExchange;
    @Basic
    @Column(name = "fFCAccountDiscAmount", nullable = false, precision = 0)
    private double fFcAccountDiscAmount;
    @Basic
    @Column(name = "fFCAccountDiscTax", nullable = false, precision = 0)
    private double fFcAccountDiscTax;
    @Basic
    @Column(name = "iSettDiscGroupID", nullable = false)
    private int iSettDiscGroupId;
    @Basic
    @Column(name = "iSettDiscPostARAPID", nullable = false)
    private long iSettDiscPostArapid;
    @Basic
    @Column(name = "cBankRef", nullable = true, length = 20)
    private String cBankRef;
    @Basic
    @Column(name = "bIsPosted", nullable = false)
    private boolean bIsPosted;
    @Basic
    @Column(name = "iMBPropertyID", nullable = true)
    private Integer iMbPropertyId;
    @Basic
    @Column(name = "iMBPortionID", nullable = true)
    private Integer iMbPortionId;
    @Basic
    @Column(name = "iMBServiceID", nullable = true)
    private Integer iMbServiceId;
    @Basic
    @Column(name = "iMBPropertyPortionServiceID", nullable = true)
    private Integer iMbPropertyPortionServiceId;
    @Basic
    @Column(name = "bMBOverride", nullable = false)
    private boolean bMbOverride;
    @Basic
    @Column(name = "iMBMeterID", nullable = true)
    private Integer iMbMeterId;
    @Basic
    @Column(name = "_btblCbBatchLines_iBranchID", nullable = true)
    private Integer btblCbBatchLinesIBranchId;
    @Basic
    @Column(name = "_btblCbBatchLines_dCreatedDate", nullable = true)
    private Date btblCbBatchLinesDCreatedDate;
    @Basic
    @Column(name = "_btblCbBatchLines_dModifiedDate", nullable = true)
    private Date btblCbBatchLinesDModifiedDate;
    @Basic
    @Column(name = "_btblCbBatchLines_iCreatedBranchID", nullable = true)
    private Integer btblCbBatchLinesICreatedBranchId;
    @Basic
    @Column(name = "_btblCbBatchLines_iModifiedBranchID", nullable = true)
    private Integer btblCbBatchLinesIModifiedBranchId;
    @Basic
    @Column(name = "_btblCbBatchLines_iCreatedAgentID", nullable = true)
    private Integer btblCbBatchLinesICreatedAgentId;
    @Basic
    @Column(name = "_btblCbBatchLines_iModifiedAgentID", nullable = true)
    private Integer btblCbBatchLinesIModifiedAgentId;
    @Basic
    @Column(name = "_btblCbBatchLines_iChangeSetID", nullable = true)
    private Integer btblCbBatchLinesIChangeSetId;
    @Basic
    @Column(name = "_btblCbBatchLines_Checksum", nullable = true)
    private Object btblCbBatchLinesChecksum;
    @Basic
    @Column(name = "fFCAccountTaxAmount", nullable = false, precision = 0)
    private double fFcAccountTaxAmount;
    @Basic
    @Column(name = "SagePayExtra1", nullable = true, length = 2147483647)
    private String sagePayExtra1;
    @Basic
    @Column(name = "SagePayExtra2", nullable = true, length = 2147483647)
    private String sagePayExtra2;
    @Basic
    @Column(name = "SagePayExtra3", nullable = true, length = 2147483647)
    private String sagePayExtra3;
    @Basic
    @Column(name = "cTaxCompanyName", nullable = true, length = 150)
    private String cTaxCompanyName;
    @Basic
    @Column(name = "cTaxCompanyRegistration", nullable = true, length = 50)
    private String cTaxCompanyRegistration;
    @Basic
    @Column(name = "cTaxRegistration", nullable = true, length = 50)
    private String cTaxRegistration;
    @Basic
    @Column(name = "xAttribute", nullable = true)
    private Object xAttribute;
    @Basic
    @Column(name = "iMajorIndustryCodeID", nullable = true)
    private Integer iMajorIndustryCodeId;

    public int getIdBatchLines() {
        return idBatchLines;
    }

    public void setIdBatchLines(int idBatchLines) {
        this.idBatchLines = idBatchLines;
    }

    public int getiBatchesId() {
        return iBatchesId;
    }

    public void setiBatchesId(int iBatchesId) {
        this.iBatchesId = iBatchesId;
    }

    public Integer getiSplitType() {
        return iSplitType;
    }

    public void setiSplitType(Integer iSplitType) {
        this.iSplitType = iSplitType;
    }

    public Integer getiSplitGroup() {
        return iSplitGroup;
    }

    public void setiSplitGroup(Integer iSplitGroup) {
        this.iSplitGroup = iSplitGroup;
    }

    public Date getdTxDate() {
        return dTxDate;
    }

    public void setdTxDate(Date dTxDate) {
        this.dTxDate = dTxDate;
    }

    public int getiModule() {
        return iModule;
    }

    public void setiModule(int iModule) {
        this.iModule = iModule;
    }

    public int getiAccountId() {
        return iAccountId;
    }

    public void setiAccountId(int iAccountId) {
        this.iAccountId = iAccountId;
    }

    public String getcDescription() {
        return cDescription;
    }

    public void setcDescription(String cDescription) {
        this.cDescription = cDescription;
    }

    public String getcReference() {
        return cReference;
    }

    public void setcReference(String cReference) {
        this.cReference = cReference;
    }

    public Double getfDebit() {
        return fDebit;
    }

    public void setfDebit(Double fDebit) {
        this.fDebit = fDebit;
    }

    public Double getfCredit() {
        return fCredit;
    }

    public void setfCredit(Double fCredit) {
        this.fCredit = fCredit;
    }

    public boolean isbReconcile() {
        return bReconcile;
    }

    public void setbReconcile(boolean bReconcile) {
        this.bReconcile = bReconcile;
    }

    public Double getfTaxAmount() {
        return fTaxAmount;
    }

    public void setfTaxAmount(Double fTaxAmount) {
        this.fTaxAmount = fTaxAmount;
    }

    public Integer getiTaxTypeId() {
        return iTaxTypeId;
    }

    public void setiTaxTypeId(Integer iTaxTypeId) {
        this.iTaxTypeId = iTaxTypeId;
    }

    public Integer getiTaxAccountId() {
        return iTaxAccountId;
    }

    public void setiTaxAccountId(Integer iTaxAccountId) {
        this.iTaxAccountId = iTaxAccountId;
    }

    public Integer getiProjectId() {
        return iProjectId;
    }

    public void setiProjectId(Integer iProjectId) {
        this.iProjectId = iProjectId;
    }

    public boolean isbPostDated() {
        return bPostDated;
    }

    public void setbPostDated(boolean bPostDated) {
        this.bPostDated = bPostDated;
    }

    public Double getfDiscPerc() {
        return fDiscPerc;
    }

    public void setfDiscPerc(Double fDiscPerc) {
        this.fDiscPerc = fDiscPerc;
    }

    public Integer getiDiscTrCodeId() {
        return iDiscTrCodeId;
    }

    public void setiDiscTrCodeId(Integer iDiscTrCodeId) {
        this.iDiscTrCodeId = iDiscTrCodeId;
    }

    public String getcDiscDesc() {
        return cDiscDesc;
    }

    public void setcDiscDesc(String cDiscDesc) {
        this.cDiscDesc = cDiscDesc;
    }

    public Integer getiDiscTaxTypeId() {
        return iDiscTaxTypeId;
    }

    public void setiDiscTaxTypeId(Integer iDiscTaxTypeId) {
        this.iDiscTaxTypeId = iDiscTaxTypeId;
    }

    public Integer getiDiscTaxAccId() {
        return iDiscTaxAccId;
    }

    public void setiDiscTaxAccId(Integer iDiscTaxAccId) {
        this.iDiscTaxAccId = iDiscTaxAccId;
    }

    public Double getfDiscTaxAmount() {
        return fDiscTaxAmount;
    }

    public void setfDiscTaxAmount(Double fDiscTaxAmount) {
        this.fDiscTaxAmount = fDiscTaxAmount;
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

    public boolean isbChequePrinted() {
        return bChequePrinted;
    }

    public void setbChequePrinted(boolean bChequePrinted) {
        this.bChequePrinted = bChequePrinted;
    }

    public Integer getiRepId() {
        return iRepId;
    }

    public void setiRepId(Integer iRepId) {
        this.iRepId = iRepId;
    }

    public Double getfExchangeRate() {
        return fExchangeRate;
    }

    public void setfExchangeRate(Double fExchangeRate) {
        this.fExchangeRate = fExchangeRate;
    }

    public Double getfDebitForeign() {
        return fDebitForeign;
    }

    public void setfDebitForeign(Double fDebitForeign) {
        this.fDebitForeign = fDebitForeign;
    }

    public Double getfCreditForeign() {
        return fCreditForeign;
    }

    public void setfCreditForeign(Double fCreditForeign) {
        this.fCreditForeign = fCreditForeign;
    }

    public Double getfTaxAmountForeign() {
        return fTaxAmountForeign;
    }

    public void setfTaxAmountForeign(Double fTaxAmountForeign) {
        this.fTaxAmountForeign = fTaxAmountForeign;
    }

    public Double getfDiscTaxAmountForeign() {
        return fDiscTaxAmountForeign;
    }

    public void setfDiscTaxAmountForeign(Double fDiscTaxAmountForeign) {
        this.fDiscTaxAmountForeign = fDiscTaxAmountForeign;
    }

    public Integer getiCbBatchLinesReconId() {
        return iCbBatchLinesReconId;
    }

    public void setiCbBatchLinesReconId(Integer iCbBatchLinesReconId) {
        this.iCbBatchLinesReconId = iCbBatchLinesReconId;
    }

    public double getfFcAccountAmount() {
        return fFcAccountAmount;
    }

    public void setfFcAccountAmount(double fFcAccountAmount) {
        this.fFcAccountAmount = fFcAccountAmount;
    }

    public double getfFcAccountExchange() {
        return fFcAccountExchange;
    }

    public void setfFcAccountExchange(double fFcAccountExchange) {
        this.fFcAccountExchange = fFcAccountExchange;
    }

    public double getfFcAccountDiscAmount() {
        return fFcAccountDiscAmount;
    }

    public void setfFcAccountDiscAmount(double fFcAccountDiscAmount) {
        this.fFcAccountDiscAmount = fFcAccountDiscAmount;
    }

    public double getfFcAccountDiscTax() {
        return fFcAccountDiscTax;
    }

    public void setfFcAccountDiscTax(double fFcAccountDiscTax) {
        this.fFcAccountDiscTax = fFcAccountDiscTax;
    }

    public int getiSettDiscGroupId() {
        return iSettDiscGroupId;
    }

    public void setiSettDiscGroupId(int iSettDiscGroupId) {
        this.iSettDiscGroupId = iSettDiscGroupId;
    }

    public long getiSettDiscPostArapid() {
        return iSettDiscPostArapid;
    }

    public void setiSettDiscPostArapid(long iSettDiscPostArapid) {
        this.iSettDiscPostArapid = iSettDiscPostArapid;
    }

    public String getcBankRef() {
        return cBankRef;
    }

    public void setcBankRef(String cBankRef) {
        this.cBankRef = cBankRef;
    }

    public boolean isbIsPosted() {
        return bIsPosted;
    }

    public void setbIsPosted(boolean bIsPosted) {
        this.bIsPosted = bIsPosted;
    }

    public Integer getiMbPropertyId() {
        return iMbPropertyId;
    }

    public void setiMbPropertyId(Integer iMbPropertyId) {
        this.iMbPropertyId = iMbPropertyId;
    }

    public Integer getiMbPortionId() {
        return iMbPortionId;
    }

    public void setiMbPortionId(Integer iMbPortionId) {
        this.iMbPortionId = iMbPortionId;
    }

    public Integer getiMbServiceId() {
        return iMbServiceId;
    }

    public void setiMbServiceId(Integer iMbServiceId) {
        this.iMbServiceId = iMbServiceId;
    }

    public Integer getiMbPropertyPortionServiceId() {
        return iMbPropertyPortionServiceId;
    }

    public void setiMbPropertyPortionServiceId(Integer iMbPropertyPortionServiceId) {
        this.iMbPropertyPortionServiceId = iMbPropertyPortionServiceId;
    }

    public boolean isbMbOverride() {
        return bMbOverride;
    }

    public void setbMbOverride(boolean bMbOverride) {
        this.bMbOverride = bMbOverride;
    }

    public Integer getiMbMeterId() {
        return iMbMeterId;
    }

    public void setiMbMeterId(Integer iMbMeterId) {
        this.iMbMeterId = iMbMeterId;
    }

    public Integer getBtblCbBatchLinesIBranchId() {
        return btblCbBatchLinesIBranchId;
    }

    public void setBtblCbBatchLinesIBranchId(Integer btblCbBatchLinesIBranchId) {
        this.btblCbBatchLinesIBranchId = btblCbBatchLinesIBranchId;
    }

    public Date getBtblCbBatchLinesDCreatedDate() {
        return btblCbBatchLinesDCreatedDate;
    }

    public void setBtblCbBatchLinesDCreatedDate(Date btblCbBatchLinesDCreatedDate) {
        this.btblCbBatchLinesDCreatedDate = btblCbBatchLinesDCreatedDate;
    }

    public Date getBtblCbBatchLinesDModifiedDate() {
        return btblCbBatchLinesDModifiedDate;
    }

    public void setBtblCbBatchLinesDModifiedDate(Date btblCbBatchLinesDModifiedDate) {
        this.btblCbBatchLinesDModifiedDate = btblCbBatchLinesDModifiedDate;
    }

    public Integer getBtblCbBatchLinesICreatedBranchId() {
        return btblCbBatchLinesICreatedBranchId;
    }

    public void setBtblCbBatchLinesICreatedBranchId(Integer btblCbBatchLinesICreatedBranchId) {
        this.btblCbBatchLinesICreatedBranchId = btblCbBatchLinesICreatedBranchId;
    }

    public Integer getBtblCbBatchLinesIModifiedBranchId() {
        return btblCbBatchLinesIModifiedBranchId;
    }

    public void setBtblCbBatchLinesIModifiedBranchId(Integer btblCbBatchLinesIModifiedBranchId) {
        this.btblCbBatchLinesIModifiedBranchId = btblCbBatchLinesIModifiedBranchId;
    }

    public Integer getBtblCbBatchLinesICreatedAgentId() {
        return btblCbBatchLinesICreatedAgentId;
    }

    public void setBtblCbBatchLinesICreatedAgentId(Integer btblCbBatchLinesICreatedAgentId) {
        this.btblCbBatchLinesICreatedAgentId = btblCbBatchLinesICreatedAgentId;
    }

    public Integer getBtblCbBatchLinesIModifiedAgentId() {
        return btblCbBatchLinesIModifiedAgentId;
    }

    public void setBtblCbBatchLinesIModifiedAgentId(Integer btblCbBatchLinesIModifiedAgentId) {
        this.btblCbBatchLinesIModifiedAgentId = btblCbBatchLinesIModifiedAgentId;
    }

    public Integer getBtblCbBatchLinesIChangeSetId() {
        return btblCbBatchLinesIChangeSetId;
    }

    public void setBtblCbBatchLinesIChangeSetId(Integer btblCbBatchLinesIChangeSetId) {
        this.btblCbBatchLinesIChangeSetId = btblCbBatchLinesIChangeSetId;
    }

    public Object getBtblCbBatchLinesChecksum() {
        return btblCbBatchLinesChecksum;
    }

    public void setBtblCbBatchLinesChecksum(Object btblCbBatchLinesChecksum) {
        this.btblCbBatchLinesChecksum = btblCbBatchLinesChecksum;
    }

    public double getfFcAccountTaxAmount() {
        return fFcAccountTaxAmount;
    }

    public void setfFcAccountTaxAmount(double fFcAccountTaxAmount) {
        this.fFcAccountTaxAmount = fFcAccountTaxAmount;
    }

    public String getSagePayExtra1() {
        return sagePayExtra1;
    }

    public void setSagePayExtra1(String sagePayExtra1) {
        this.sagePayExtra1 = sagePayExtra1;
    }

    public String getSagePayExtra2() {
        return sagePayExtra2;
    }

    public void setSagePayExtra2(String sagePayExtra2) {
        this.sagePayExtra2 = sagePayExtra2;
    }

    public String getSagePayExtra3() {
        return sagePayExtra3;
    }

    public void setSagePayExtra3(String sagePayExtra3) {
        this.sagePayExtra3 = sagePayExtra3;
    }

    public String getcTaxCompanyName() {
        return cTaxCompanyName;
    }

    public void setcTaxCompanyName(String cTaxCompanyName) {
        this.cTaxCompanyName = cTaxCompanyName;
    }

    public String getcTaxCompanyRegistration() {
        return cTaxCompanyRegistration;
    }

    public void setcTaxCompanyRegistration(String cTaxCompanyRegistration) {
        this.cTaxCompanyRegistration = cTaxCompanyRegistration;
    }

    public String getcTaxRegistration() {
        return cTaxRegistration;
    }

    public void setcTaxRegistration(String cTaxRegistration) {
        this.cTaxRegistration = cTaxRegistration;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SESBtblCbBatchLinesEntity that = (SESBtblCbBatchLinesEntity) o;
        return idBatchLines == that.idBatchLines && iBatchesId == that.iBatchesId && iModule == that.iModule && iAccountId == that.iAccountId && bReconcile == that.bReconcile && bPostDated == that.bPostDated && bPrintCheque == that.bPrintCheque && bChequePrinted == that.bChequePrinted && Double.compare(that.fFcAccountAmount, fFcAccountAmount) == 0 && Double.compare(that.fFcAccountExchange, fFcAccountExchange) == 0 && Double.compare(that.fFcAccountDiscAmount, fFcAccountDiscAmount) == 0 && Double.compare(that.fFcAccountDiscTax, fFcAccountDiscTax) == 0 && iSettDiscGroupId == that.iSettDiscGroupId && iSettDiscPostArapid == that.iSettDiscPostArapid && bIsPosted == that.bIsPosted && bMbOverride == that.bMbOverride && Double.compare(that.fFcAccountTaxAmount, fFcAccountTaxAmount) == 0 && Objects.equals(iSplitType, that.iSplitType) && Objects.equals(iSplitGroup, that.iSplitGroup) && Objects.equals(dTxDate, that.dTxDate) && Objects.equals(cDescription, that.cDescription) && Objects.equals(cReference, that.cReference) && Objects.equals(fDebit, that.fDebit) && Objects.equals(fCredit, that.fCredit) && Objects.equals(fTaxAmount, that.fTaxAmount) && Objects.equals(iTaxTypeId, that.iTaxTypeId) && Objects.equals(iTaxAccountId, that.iTaxAccountId) && Objects.equals(iProjectId, that.iProjectId) && Objects.equals(fDiscPerc, that.fDiscPerc) && Objects.equals(iDiscTrCodeId, that.iDiscTrCodeId) && Objects.equals(cDiscDesc, that.cDiscDesc) && Objects.equals(iDiscTaxTypeId, that.iDiscTaxTypeId) && Objects.equals(iDiscTaxAccId, that.iDiscTaxAccId) && Objects.equals(fDiscTaxAmount, that.fDiscTaxAmount) && Objects.equals(cPayeeName, that.cPayeeName) && Objects.equals(iRepId, that.iRepId) && Objects.equals(fExchangeRate, that.fExchangeRate) && Objects.equals(fDebitForeign, that.fDebitForeign) && Objects.equals(fCreditForeign, that.fCreditForeign) && Objects.equals(fTaxAmountForeign, that.fTaxAmountForeign) && Objects.equals(fDiscTaxAmountForeign, that.fDiscTaxAmountForeign) && Objects.equals(iCbBatchLinesReconId, that.iCbBatchLinesReconId) && Objects.equals(cBankRef, that.cBankRef) && Objects.equals(iMbPropertyId, that.iMbPropertyId) && Objects.equals(iMbPortionId, that.iMbPortionId) && Objects.equals(iMbServiceId, that.iMbServiceId) && Objects.equals(iMbPropertyPortionServiceId, that.iMbPropertyPortionServiceId) && Objects.equals(iMbMeterId, that.iMbMeterId) && Objects.equals(btblCbBatchLinesIBranchId, that.btblCbBatchLinesIBranchId) && Objects.equals(btblCbBatchLinesDCreatedDate, that.btblCbBatchLinesDCreatedDate) && Objects.equals(btblCbBatchLinesDModifiedDate, that.btblCbBatchLinesDModifiedDate) && Objects.equals(btblCbBatchLinesICreatedBranchId, that.btblCbBatchLinesICreatedBranchId) && Objects.equals(btblCbBatchLinesIModifiedBranchId, that.btblCbBatchLinesIModifiedBranchId) && Objects.equals(btblCbBatchLinesICreatedAgentId, that.btblCbBatchLinesICreatedAgentId) && Objects.equals(btblCbBatchLinesIModifiedAgentId, that.btblCbBatchLinesIModifiedAgentId) && Objects.equals(btblCbBatchLinesIChangeSetId, that.btblCbBatchLinesIChangeSetId) && Objects.equals(btblCbBatchLinesChecksum, that.btblCbBatchLinesChecksum) && Objects.equals(sagePayExtra1, that.sagePayExtra1) && Objects.equals(sagePayExtra2, that.sagePayExtra2) && Objects.equals(sagePayExtra3, that.sagePayExtra3) && Objects.equals(cTaxCompanyName, that.cTaxCompanyName) && Objects.equals(cTaxCompanyRegistration, that.cTaxCompanyRegistration) && Objects.equals(cTaxRegistration, that.cTaxRegistration) && Objects.equals(xAttribute, that.xAttribute) && Objects.equals(iMajorIndustryCodeId, that.iMajorIndustryCodeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idBatchLines, iBatchesId, iSplitType, iSplitGroup, dTxDate, iModule, iAccountId, cDescription, cReference, fDebit, fCredit, bReconcile, fTaxAmount, iTaxTypeId, iTaxAccountId, iProjectId, bPostDated, fDiscPerc, iDiscTrCodeId, cDiscDesc, iDiscTaxTypeId, iDiscTaxAccId, fDiscTaxAmount, cPayeeName, bPrintCheque, bChequePrinted, iRepId, fExchangeRate, fDebitForeign, fCreditForeign, fTaxAmountForeign, fDiscTaxAmountForeign, iCbBatchLinesReconId, fFcAccountAmount, fFcAccountExchange, fFcAccountDiscAmount, fFcAccountDiscTax, iSettDiscGroupId, iSettDiscPostArapid, cBankRef, bIsPosted, iMbPropertyId, iMbPortionId, iMbServiceId, iMbPropertyPortionServiceId, bMbOverride, iMbMeterId, btblCbBatchLinesIBranchId, btblCbBatchLinesDCreatedDate, btblCbBatchLinesDModifiedDate, btblCbBatchLinesICreatedBranchId, btblCbBatchLinesIModifiedBranchId, btblCbBatchLinesICreatedAgentId, btblCbBatchLinesIModifiedAgentId, btblCbBatchLinesIChangeSetId, btblCbBatchLinesChecksum, fFcAccountTaxAmount, sagePayExtra1, sagePayExtra2, sagePayExtra3, cTaxCompanyName, cTaxCompanyRegistration, cTaxRegistration, xAttribute, iMajorIndustryCodeId);
    }
}
