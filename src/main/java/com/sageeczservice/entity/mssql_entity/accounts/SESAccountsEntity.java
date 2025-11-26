package com.sageeczservice.entity.mssql_entity.accounts;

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
@Table(name = "Accounts", schema = "dbo", catalog = "`ECZ 2023 Test2`")

public class SESAccountsEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "AccountLink")
    private int accountLink;
    @Basic
    @Column(name = "Master_Sub_Account")
    private String masterSubAccount;
    @Basic
    @Column(name = "AccountLevel")
    private Integer accountLevel;
    @Basic
    @Column(name = "Account")
    private String account;
    @Basic
    @Column(name = "iAccountType")
    private int iAccountType;
    @Basic
    @Column(name = "SubAccOfLink")
    private Integer subAccOfLink;
    @Basic
    @Column(name = "Dept")
    private String dept;
    @Basic
    @Column(name = "Brch")
    private String brch;
    @Basic
    @Column(name = "Jr")
    private boolean jr;
    @Basic
    @Column(name = "Description")
    private String description;
    @Basic
    @Column(name = "CaseAcc")
    private String caseAcc;
    @Basic
    @Column(name = "ActiveAccount")
    private boolean activeAccount;
    @Basic
    @Column(name = "dAccountsTimeStamp")
    private Date dAccountsTimeStamp;
    @Basic
    @Column(name = "cNextChequeNum")
    private String cNextChequeNum;
    @Basic
    @Column(name = "iGLSegment0ID")
    private Integer iGlSegment0Id;
    @Basic
    @Column(name = "iGLSegment1ID")
    private Integer iGlSegment1Id;
    @Basic
    @Column(name = "iGLSegment2ID")
    private Integer iGlSegment2Id;
    @Basic
    @Column(name = "iGLSegment3ID")
    private Integer iGlSegment3Id;
    @Basic
    @Column(name = "iGLSegment4ID")
    private Integer iGlSegment4Id;
    @Basic
    @Column(name = "iGLSegment5ID")
    private Integer iGlSegment5Id;
    @Basic
    @Column(name = "iGLSegment6ID")
    private Integer iGlSegment6Id;
    @Basic
    @Column(name = "iGLSegment7ID")
    private Integer iGlSegment7Id;
    @Basic
    @Column(name = "iGLSegment8ID")
    private Integer iGlSegment8Id;
    @Basic
    @Column(name = "iGLSegment9ID")
    private Integer iGlSegment9Id;
    @Basic
    @Column(name = "iReportCategoryID")
    private Integer iReportCategoryId;
    @Basic
    @Column(name = "fBankStatementBalance")
    private Double fBankStatementBalance;
    @Basic
    @Column(name = "cExtDescription")
    private String cExtDescription;
    @Basic
    @Column(name = "iTaxTypeINVID")
    private Integer iTaxTypeInvid;
    @Basic
    @Column(name = "iTaxTypeCRNID")
    private Integer iTaxTypeCrnid;
    @Basic
    @Column(name = "iTaxTypeGRVID")
    private Integer iTaxTypeGrvid;
    @Basic
    @Column(name = "iTaxTypeRTSID")
    private Integer iTaxTypeRtsid;
    @Basic
    @Column(name = "iAllowICSales")
    private boolean iAllowIcSales;
    @Basic
    @Column(name = "iAllowICPurchases")
    private boolean iAllowIcPurchases;
    @Basic
    @Column(name = "iMBReportingCategoryID")
    private Integer iMbReportingCategoryId;
    @Basic
    @Column(name = "iMBCashFlowCategoryID")
    private Integer iMbCashFlowCategoryId;
    @Basic
    @Column(name = "bMBIsAsset")
    private boolean bMbIsAsset;
    @Basic
    @Column(name = "bMBIsGrant")
    private boolean bMbIsGrant;
    @Basic
    @Column(name = "iMBAssetClassificationID")
    private Integer iMbAssetClassificationId;
    @Basic
    @Column(name = "iMBAssetCategoryID")
    private Integer iMbAssetCategoryId;
    @Basic
    @Column(name = "iMBAssetTypeID")
    private Integer iMbAssetTypeId;
    @Basic
    @Column(name = "iMBGrantLevel1TypeID")
    private Integer iMbGrantLevel1TypeId;
    @Basic
    @Column(name = "iMBGrantLevel2TypeID")
    private Integer iMbGrantLevel2TypeId;
    @Basic
    @Column(name = "iMBGrantLevel3TypeID")
    private Integer iMbGrantLevel3TypeId;
    @Basic
    @Column(name = "bIsBranchLoanAccount")
    private boolean bIsBranchLoanAccount;
    @Basic
    @Column(name = "bForeignBankAcc")
    private boolean bForeignBankAcc;
    @Basic
    @Column(name = "iForeignBankCurrencyID")
    private Integer iForeignBankCurrencyId;
    @Basic
    @Column(name = "iForeignBankPEXAccID")
    private Integer iForeignBankPexAccId;
    @Basic
    @Column(name = "iForeignBankLEXAccID")
    private Integer iForeignBankLexAccId;
    @Basic
    @Column(name = "bRevalueWithSellingRate")
    private boolean bRevalueWithSellingRate;
    @Basic
    @Column(name = "bPaymentsBasedTax")
    private boolean bPaymentsBasedTax;
    @Basic
    @Column(name = "cBankName")
    private String cBankName;
    @Basic
    @Column(name = "cBankAccountName")
    private String cBankAccountName;
    @Basic
    @Column(name = "cBankCode")
    private String cBankCode;
    @Basic
    @Column(name = "cBankAccountNumber")
    private String cBankAccountNumber;
    @Basic
    @Column(name = "cBranchName")
    private String cBranchName;
    @Basic
    @Column(name = "cSEPABranchCode")
    private String cSepaBranchCode;
    @Basic
    @Column(name = "cBankRefNr")
    private String cBankRefNr;
    @Basic
    @Column(name = "Accounts_iBranchID")
    private Integer accountsIBranchId;
    @Basic
    @Column(name = "Accounts_dCreatedDate")
    private Date accountsDCreatedDate;
    @Basic
    @Column(name = "Accounts_dModifiedDate")
    private Date accountsDModifiedDate;
    @Basic
    @Column(name = "Accounts_iCreatedBranchID")
    private Integer accountsICreatedBranchId;
    @Basic
    @Column(name = "Accounts_iModifiedBranchID")
    private Integer accountsIModifiedBranchId;
    @Basic
    @Column(name = "Accounts_iCreatedAgentID")
    private Integer accountsICreatedAgentId;
    @Basic
    @Column(name = "Accounts_iModifiedAgentID")
    private Integer accountsIModifiedAgentId;
    @Basic
    @Column(name = "Accounts_iChangeSetID")
    private Integer accountsIChangeSetId;
    @Basic
    @Column(name = "Accounts_Checksum")
    private Byte accountsChecksum;
    @Basic
    @Column(name = "ulGLSector1")
    private String ulGlSector1;
    @Basic
    @Column(name = "ulGLSector2")
    private String ulGlSector2;
    @Basic
    @Column(name = "ulGLSector3")
    private String ulGlSector3;
    @Basic
    @Column(name = "ulGLSector4")
    private String ulGlSector4;
    @Basic
    @Column(name = "ulGLSector5")
    private String ulGlSector5;
    @Basic
    @Column(name = "ulGLSector6")
    private String ulGlSector6;
    @Basic
    @Column(name = "ulGLSector7")
    private String ulGlSector7;
    @Basic
    @Column(name = "ulGLSector8")
    private String ulGlSector8;
    @Basic
    @Column(name = "ulGLSector9")
    private String ulGlSector9;
    @Basic
    @Column(name = "ulGLSector10")
    private String ulGlSector10;
    @Basic
    @Column(name = "ulGLCostCentre")
    private String ulGlCostCentre;
    @Basic
    @Column(name = "iAttributeGroupID")
    private int iAttributeGroupId;
    @Basic
    @Column(name = "xAttribute")
    private Byte xAttribute;
    @Basic
    @Column(name = "cSBFBankAccountID")
    private String cSbfBankAccountId;

    public int getAccountLink() {
        return accountLink;
    }

    public void setAccountLink(int accountLink) {
        this.accountLink = accountLink;
    }

    public String getMasterSubAccount() {
        return masterSubAccount;
    }

    public void setMasterSubAccount(String masterSubAccount) {
        this.masterSubAccount = masterSubAccount;
    }

    public Integer getAccountLevel() {
        return accountLevel;
    }

    public void setAccountLevel(Integer accountLevel) {
        this.accountLevel = accountLevel;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public int getiAccountType() {
        return iAccountType;
    }

    public void setiAccountType(int iAccountType) {
        this.iAccountType = iAccountType;
    }

    public Integer getSubAccOfLink() {
        return subAccOfLink;
    }

    public void setSubAccOfLink(Integer subAccOfLink) {
        this.subAccOfLink = subAccOfLink;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getBrch() {
        return brch;
    }

    public void setBrch(String brch) {
        this.brch = brch;
    }

    public boolean isJr() {
        return jr;
    }

    public void setJr(boolean jr) {
        this.jr = jr;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCaseAcc() {
        return caseAcc;
    }

    public void setCaseAcc(String caseAcc) {
        this.caseAcc = caseAcc;
    }

    public boolean isActiveAccount() {
        return activeAccount;
    }

    public void setActiveAccount(boolean activeAccount) {
        this.activeAccount = activeAccount;
    }

    public Date getdAccountsTimeStamp() {
        return dAccountsTimeStamp;
    }

    public void setdAccountsTimeStamp(Date dAccountsTimeStamp) {
        this.dAccountsTimeStamp = dAccountsTimeStamp;
    }

    public String getcNextChequeNum() {
        return cNextChequeNum;
    }

    public void setcNextChequeNum(String cNextChequeNum) {
        this.cNextChequeNum = cNextChequeNum;
    }

    public Integer getiGlSegment0Id() {
        return iGlSegment0Id;
    }

    public void setiGlSegment0Id(Integer iGlSegment0Id) {
        this.iGlSegment0Id = iGlSegment0Id;
    }

    public Integer getiGlSegment1Id() {
        return iGlSegment1Id;
    }

    public void setiGlSegment1Id(Integer iGlSegment1Id) {
        this.iGlSegment1Id = iGlSegment1Id;
    }

    public Integer getiGlSegment2Id() {
        return iGlSegment2Id;
    }

    public void setiGlSegment2Id(Integer iGlSegment2Id) {
        this.iGlSegment2Id = iGlSegment2Id;
    }

    public Integer getiGlSegment3Id() {
        return iGlSegment3Id;
    }

    public void setiGlSegment3Id(Integer iGlSegment3Id) {
        this.iGlSegment3Id = iGlSegment3Id;
    }

    public Integer getiGlSegment4Id() {
        return iGlSegment4Id;
    }

    public void setiGlSegment4Id(Integer iGlSegment4Id) {
        this.iGlSegment4Id = iGlSegment4Id;
    }

    public Integer getiGlSegment5Id() {
        return iGlSegment5Id;
    }

    public void setiGlSegment5Id(Integer iGlSegment5Id) {
        this.iGlSegment5Id = iGlSegment5Id;
    }

    public Integer getiGlSegment6Id() {
        return iGlSegment6Id;
    }

    public void setiGlSegment6Id(Integer iGlSegment6Id) {
        this.iGlSegment6Id = iGlSegment6Id;
    }

    public Integer getiGlSegment7Id() {
        return iGlSegment7Id;
    }

    public void setiGlSegment7Id(Integer iGlSegment7Id) {
        this.iGlSegment7Id = iGlSegment7Id;
    }

    public Integer getiGlSegment8Id() {
        return iGlSegment8Id;
    }

    public void setiGlSegment8Id(Integer iGlSegment8Id) {
        this.iGlSegment8Id = iGlSegment8Id;
    }

    public Integer getiGlSegment9Id() {
        return iGlSegment9Id;
    }

    public void setiGlSegment9Id(Integer iGlSegment9Id) {
        this.iGlSegment9Id = iGlSegment9Id;
    }

    public Integer getiReportCategoryId() {
        return iReportCategoryId;
    }

    public void setiReportCategoryId(Integer iReportCategoryId) {
        this.iReportCategoryId = iReportCategoryId;
    }

    public Double getfBankStatementBalance() {
        return fBankStatementBalance;
    }

    public void setfBankStatementBalance(Double fBankStatementBalance) {
        this.fBankStatementBalance = fBankStatementBalance;
    }

    public String getcExtDescription() {
        return cExtDescription;
    }

    public void setcExtDescription(String cExtDescription) {
        this.cExtDescription = cExtDescription;
    }

    public Integer getiTaxTypeInvid() {
        return iTaxTypeInvid;
    }

    public void setiTaxTypeInvid(Integer iTaxTypeInvid) {
        this.iTaxTypeInvid = iTaxTypeInvid;
    }

    public Integer getiTaxTypeCrnid() {
        return iTaxTypeCrnid;
    }

    public void setiTaxTypeCrnid(Integer iTaxTypeCrnid) {
        this.iTaxTypeCrnid = iTaxTypeCrnid;
    }

    public Integer getiTaxTypeGrvid() {
        return iTaxTypeGrvid;
    }

    public void setiTaxTypeGrvid(Integer iTaxTypeGrvid) {
        this.iTaxTypeGrvid = iTaxTypeGrvid;
    }

    public Integer getiTaxTypeRtsid() {
        return iTaxTypeRtsid;
    }

    public void setiTaxTypeRtsid(Integer iTaxTypeRtsid) {
        this.iTaxTypeRtsid = iTaxTypeRtsid;
    }

    public boolean isiAllowIcSales() {
        return iAllowIcSales;
    }

    public void setiAllowIcSales(boolean iAllowIcSales) {
        this.iAllowIcSales = iAllowIcSales;
    }

    public boolean isiAllowIcPurchases() {
        return iAllowIcPurchases;
    }

    public void setiAllowIcPurchases(boolean iAllowIcPurchases) {
        this.iAllowIcPurchases = iAllowIcPurchases;
    }

    public Integer getiMbReportingCategoryId() {
        return iMbReportingCategoryId;
    }

    public void setiMbReportingCategoryId(Integer iMbReportingCategoryId) {
        this.iMbReportingCategoryId = iMbReportingCategoryId;
    }

    public Integer getiMbCashFlowCategoryId() {
        return iMbCashFlowCategoryId;
    }

    public void setiMbCashFlowCategoryId(Integer iMbCashFlowCategoryId) {
        this.iMbCashFlowCategoryId = iMbCashFlowCategoryId;
    }

    public boolean isbMbIsAsset() {
        return bMbIsAsset;
    }

    public void setbMbIsAsset(boolean bMbIsAsset) {
        this.bMbIsAsset = bMbIsAsset;
    }

    public boolean isbMbIsGrant() {
        return bMbIsGrant;
    }

    public void setbMbIsGrant(boolean bMbIsGrant) {
        this.bMbIsGrant = bMbIsGrant;
    }

    public Integer getiMbAssetClassificationId() {
        return iMbAssetClassificationId;
    }

    public void setiMbAssetClassificationId(Integer iMbAssetClassificationId) {
        this.iMbAssetClassificationId = iMbAssetClassificationId;
    }

    public Integer getiMbAssetCategoryId() {
        return iMbAssetCategoryId;
    }

    public void setiMbAssetCategoryId(Integer iMbAssetCategoryId) {
        this.iMbAssetCategoryId = iMbAssetCategoryId;
    }

    public Integer getiMbAssetTypeId() {
        return iMbAssetTypeId;
    }

    public void setiMbAssetTypeId(Integer iMbAssetTypeId) {
        this.iMbAssetTypeId = iMbAssetTypeId;
    }

    public Integer getiMbGrantLevel1TypeId() {
        return iMbGrantLevel1TypeId;
    }

    public void setiMbGrantLevel1TypeId(Integer iMbGrantLevel1TypeId) {
        this.iMbGrantLevel1TypeId = iMbGrantLevel1TypeId;
    }

    public Integer getiMbGrantLevel2TypeId() {
        return iMbGrantLevel2TypeId;
    }

    public void setiMbGrantLevel2TypeId(Integer iMbGrantLevel2TypeId) {
        this.iMbGrantLevel2TypeId = iMbGrantLevel2TypeId;
    }

    public Integer getiMbGrantLevel3TypeId() {
        return iMbGrantLevel3TypeId;
    }

    public void setiMbGrantLevel3TypeId(Integer iMbGrantLevel3TypeId) {
        this.iMbGrantLevel3TypeId = iMbGrantLevel3TypeId;
    }

    public boolean isbIsBranchLoanAccount() {
        return bIsBranchLoanAccount;
    }

    public void setbIsBranchLoanAccount(boolean bIsBranchLoanAccount) {
        this.bIsBranchLoanAccount = bIsBranchLoanAccount;
    }

    public boolean isbForeignBankAcc() {
        return bForeignBankAcc;
    }

    public void setbForeignBankAcc(boolean bForeignBankAcc) {
        this.bForeignBankAcc = bForeignBankAcc;
    }

    public Integer getiForeignBankCurrencyId() {
        return iForeignBankCurrencyId;
    }

    public void setiForeignBankCurrencyId(Integer iForeignBankCurrencyId) {
        this.iForeignBankCurrencyId = iForeignBankCurrencyId;
    }

    public Integer getiForeignBankPexAccId() {
        return iForeignBankPexAccId;
    }

    public void setiForeignBankPexAccId(Integer iForeignBankPexAccId) {
        this.iForeignBankPexAccId = iForeignBankPexAccId;
    }

    public Integer getiForeignBankLexAccId() {
        return iForeignBankLexAccId;
    }

    public void setiForeignBankLexAccId(Integer iForeignBankLexAccId) {
        this.iForeignBankLexAccId = iForeignBankLexAccId;
    }

    public boolean isbRevalueWithSellingRate() {
        return bRevalueWithSellingRate;
    }

    public void setbRevalueWithSellingRate(boolean bRevalueWithSellingRate) {
        this.bRevalueWithSellingRate = bRevalueWithSellingRate;
    }

    public boolean isbPaymentsBasedTax() {
        return bPaymentsBasedTax;
    }

    public void setbPaymentsBasedTax(boolean bPaymentsBasedTax) {
        this.bPaymentsBasedTax = bPaymentsBasedTax;
    }

    public String getcBankName() {
        return cBankName;
    }

    public void setcBankName(String cBankName) {
        this.cBankName = cBankName;
    }

    public String getcBankAccountName() {
        return cBankAccountName;
    }

    public void setcBankAccountName(String cBankAccountName) {
        this.cBankAccountName = cBankAccountName;
    }

    public String getcBankCode() {
        return cBankCode;
    }

    public void setcBankCode(String cBankCode) {
        this.cBankCode = cBankCode;
    }

    public String getcBankAccountNumber() {
        return cBankAccountNumber;
    }

    public void setcBankAccountNumber(String cBankAccountNumber) {
        this.cBankAccountNumber = cBankAccountNumber;
    }

    public String getcBranchName() {
        return cBranchName;
    }

    public void setcBranchName(String cBranchName) {
        this.cBranchName = cBranchName;
    }

    public String getcSepaBranchCode() {
        return cSepaBranchCode;
    }

    public void setcSepaBranchCode(String cSepaBranchCode) {
        this.cSepaBranchCode = cSepaBranchCode;
    }

    public String getcBankRefNr() {
        return cBankRefNr;
    }

    public void setcBankRefNr(String cBankRefNr) {
        this.cBankRefNr = cBankRefNr;
    }

    public Integer getAccountsIBranchId() {
        return accountsIBranchId;
    }

    public void setAccountsIBranchId(Integer accountsIBranchId) {
        this.accountsIBranchId = accountsIBranchId;
    }

    public Date getAccountsDCreatedDate() {
        return accountsDCreatedDate;
    }

    public void setAccountsDCreatedDate(Date accountsDCreatedDate) {
        this.accountsDCreatedDate = accountsDCreatedDate;
    }

    public Date getAccountsDModifiedDate() {
        return accountsDModifiedDate;
    }

    public void setAccountsDModifiedDate(Date accountsDModifiedDate) {
        this.accountsDModifiedDate = accountsDModifiedDate;
    }

    public Integer getAccountsICreatedBranchId() {
        return accountsICreatedBranchId;
    }

    public void setAccountsICreatedBranchId(Integer accountsICreatedBranchId) {
        this.accountsICreatedBranchId = accountsICreatedBranchId;
    }

    public Integer getAccountsIModifiedBranchId() {
        return accountsIModifiedBranchId;
    }

    public void setAccountsIModifiedBranchId(Integer accountsIModifiedBranchId) {
        this.accountsIModifiedBranchId = accountsIModifiedBranchId;
    }

    public Integer getAccountsICreatedAgentId() {
        return accountsICreatedAgentId;
    }

    public void setAccountsICreatedAgentId(Integer accountsICreatedAgentId) {
        this.accountsICreatedAgentId = accountsICreatedAgentId;
    }

    public Integer getAccountsIModifiedAgentId() {
        return accountsIModifiedAgentId;
    }

    public void setAccountsIModifiedAgentId(Integer accountsIModifiedAgentId) {
        this.accountsIModifiedAgentId = accountsIModifiedAgentId;
    }

    public Integer getAccountsIChangeSetId() {
        return accountsIChangeSetId;
    }

    public void setAccountsIChangeSetId(Integer accountsIChangeSetId) {
        this.accountsIChangeSetId = accountsIChangeSetId;
    }

    public Byte getAccountsChecksum() {
        return accountsChecksum;
    }

    public void setAccountsChecksum(Byte accountsChecksum) {
        this.accountsChecksum = accountsChecksum;
    }

    public String getUlGlSector1() {
        return ulGlSector1;
    }

    public void setUlGlSector1(String ulGlSector1) {
        this.ulGlSector1 = ulGlSector1;
    }

    public String getUlGlSector2() {
        return ulGlSector2;
    }

    public void setUlGlSector2(String ulGlSector2) {
        this.ulGlSector2 = ulGlSector2;
    }

    public String getUlGlSector3() {
        return ulGlSector3;
    }

    public void setUlGlSector3(String ulGlSector3) {
        this.ulGlSector3 = ulGlSector3;
    }

    public String getUlGlSector4() {
        return ulGlSector4;
    }

    public void setUlGlSector4(String ulGlSector4) {
        this.ulGlSector4 = ulGlSector4;
    }

    public String getUlGlSector5() {
        return ulGlSector5;
    }

    public void setUlGlSector5(String ulGlSector5) {
        this.ulGlSector5 = ulGlSector5;
    }

    public String getUlGlSector6() {
        return ulGlSector6;
    }

    public void setUlGlSector6(String ulGlSector6) {
        this.ulGlSector6 = ulGlSector6;
    }

    public String getUlGlSector7() {
        return ulGlSector7;
    }

    public void setUlGlSector7(String ulGlSector7) {
        this.ulGlSector7 = ulGlSector7;
    }

    public String getUlGlSector8() {
        return ulGlSector8;
    }

    public void setUlGlSector8(String ulGlSector8) {
        this.ulGlSector8 = ulGlSector8;
    }

    public String getUlGlSector9() {
        return ulGlSector9;
    }

    public void setUlGlSector9(String ulGlSector9) {
        this.ulGlSector9 = ulGlSector9;
    }

    public String getUlGlSector10() {
        return ulGlSector10;
    }

    public void setUlGlSector10(String ulGlSector10) {
        this.ulGlSector10 = ulGlSector10;
    }

    public String getUlGlCostCentre() {
        return ulGlCostCentre;
    }

    public void setUlGlCostCentre(String ulGlCostCentre) {
        this.ulGlCostCentre = ulGlCostCentre;
    }

    public int getiAttributeGroupId() {
        return iAttributeGroupId;
    }

    public void setiAttributeGroupId(int iAttributeGroupId) {
        this.iAttributeGroupId = iAttributeGroupId;
    }

    public Byte getxAttribute() {
        return xAttribute;
    }

    public void setxAttribute (Byte xAttribute) {
        this.xAttribute = xAttribute;
    }

    public String getcSbfBankAccountId() {
        return cSbfBankAccountId;
    }

    public void setcSbfBankAccountId(String cSbfBankAccountId) {
        this.cSbfBankAccountId = cSbfBankAccountId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SESAccountsEntity that = (SESAccountsEntity) o;
        return accountLink == that.accountLink && iAccountType == that.iAccountType && jr == that.jr && activeAccount == that.activeAccount && iAllowIcSales == that.iAllowIcSales && iAllowIcPurchases == that.iAllowIcPurchases && bMbIsAsset == that.bMbIsAsset && bMbIsGrant == that.bMbIsGrant && bIsBranchLoanAccount == that.bIsBranchLoanAccount && bForeignBankAcc == that.bForeignBankAcc && bRevalueWithSellingRate == that.bRevalueWithSellingRate && bPaymentsBasedTax == that.bPaymentsBasedTax && iAttributeGroupId == that.iAttributeGroupId && Objects.equals(masterSubAccount, that.masterSubAccount) && Objects.equals(accountLevel, that.accountLevel) && Objects.equals(account, that.account) && Objects.equals(subAccOfLink, that.subAccOfLink) && Objects.equals(dept, that.dept) && Objects.equals(brch, that.brch) && Objects.equals(description, that.description) && Objects.equals(caseAcc, that.caseAcc) && Objects.equals(dAccountsTimeStamp, that.dAccountsTimeStamp) && Objects.equals(cNextChequeNum, that.cNextChequeNum) && Objects.equals(iGlSegment0Id, that.iGlSegment0Id) && Objects.equals(iGlSegment1Id, that.iGlSegment1Id) && Objects.equals(iGlSegment2Id, that.iGlSegment2Id) && Objects.equals(iGlSegment3Id, that.iGlSegment3Id) && Objects.equals(iGlSegment4Id, that.iGlSegment4Id) && Objects.equals(iGlSegment5Id, that.iGlSegment5Id) && Objects.equals(iGlSegment6Id, that.iGlSegment6Id) && Objects.equals(iGlSegment7Id, that.iGlSegment7Id) && Objects.equals(iGlSegment8Id, that.iGlSegment8Id) && Objects.equals(iGlSegment9Id, that.iGlSegment9Id) && Objects.equals(iReportCategoryId, that.iReportCategoryId) && Objects.equals(fBankStatementBalance, that.fBankStatementBalance) && Objects.equals(cExtDescription, that.cExtDescription) && Objects.equals(iTaxTypeInvid, that.iTaxTypeInvid) && Objects.equals(iTaxTypeCrnid, that.iTaxTypeCrnid) && Objects.equals(iTaxTypeGrvid, that.iTaxTypeGrvid) && Objects.equals(iTaxTypeRtsid, that.iTaxTypeRtsid) && Objects.equals(iMbReportingCategoryId, that.iMbReportingCategoryId) && Objects.equals(iMbCashFlowCategoryId, that.iMbCashFlowCategoryId) && Objects.equals(iMbAssetClassificationId, that.iMbAssetClassificationId) && Objects.equals(iMbAssetCategoryId, that.iMbAssetCategoryId) && Objects.equals(iMbAssetTypeId, that.iMbAssetTypeId) && Objects.equals(iMbGrantLevel1TypeId, that.iMbGrantLevel1TypeId) && Objects.equals(iMbGrantLevel2TypeId, that.iMbGrantLevel2TypeId) && Objects.equals(iMbGrantLevel3TypeId, that.iMbGrantLevel3TypeId) && Objects.equals(iForeignBankCurrencyId, that.iForeignBankCurrencyId) && Objects.equals(iForeignBankPexAccId, that.iForeignBankPexAccId) && Objects.equals(iForeignBankLexAccId, that.iForeignBankLexAccId) && Objects.equals(cBankName, that.cBankName) && Objects.equals(cBankAccountName, that.cBankAccountName) && Objects.equals(cBankCode, that.cBankCode) && Objects.equals(cBankAccountNumber, that.cBankAccountNumber) && Objects.equals(cBranchName, that.cBranchName) && Objects.equals(cSepaBranchCode, that.cSepaBranchCode) && Objects.equals(cBankRefNr, that.cBankRefNr) && Objects.equals(accountsIBranchId, that.accountsIBranchId) && Objects.equals(accountsDCreatedDate, that.accountsDCreatedDate) && Objects.equals(accountsDModifiedDate, that.accountsDModifiedDate) && Objects.equals(accountsICreatedBranchId, that.accountsICreatedBranchId) && Objects.equals(accountsIModifiedBranchId, that.accountsIModifiedBranchId) && Objects.equals(accountsICreatedAgentId, that.accountsICreatedAgentId) && Objects.equals(accountsIModifiedAgentId, that.accountsIModifiedAgentId) && Objects.equals(accountsIChangeSetId, that.accountsIChangeSetId) && Objects.equals(accountsChecksum, that.accountsChecksum) && Objects.equals(ulGlSector1, that.ulGlSector1) && Objects.equals(ulGlSector2, that.ulGlSector2) && Objects.equals(ulGlSector3, that.ulGlSector3) && Objects.equals(ulGlSector4, that.ulGlSector4) && Objects.equals(ulGlSector5, that.ulGlSector5) && Objects.equals(ulGlSector6, that.ulGlSector6) && Objects.equals(ulGlSector7, that.ulGlSector7) && Objects.equals(ulGlSector8, that.ulGlSector8) && Objects.equals(ulGlSector9, that.ulGlSector9) && Objects.equals(ulGlSector10, that.ulGlSector10) && Objects.equals(ulGlCostCentre, that.ulGlCostCentre) && Objects.equals(xAttribute, that.xAttribute) && Objects.equals(cSbfBankAccountId, that.cSbfBankAccountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountLink, masterSubAccount, accountLevel, account, iAccountType, subAccOfLink, dept, brch, jr, description, caseAcc, activeAccount, dAccountsTimeStamp, cNextChequeNum, iGlSegment0Id, iGlSegment1Id, iGlSegment2Id, iGlSegment3Id, iGlSegment4Id, iGlSegment5Id, iGlSegment6Id, iGlSegment7Id, iGlSegment8Id, iGlSegment9Id, iReportCategoryId, fBankStatementBalance, cExtDescription, iTaxTypeInvid, iTaxTypeCrnid, iTaxTypeGrvid, iTaxTypeRtsid, iAllowIcSales, iAllowIcPurchases, iMbReportingCategoryId, iMbCashFlowCategoryId, bMbIsAsset, bMbIsGrant, iMbAssetClassificationId, iMbAssetCategoryId, iMbAssetTypeId, iMbGrantLevel1TypeId, iMbGrantLevel2TypeId, iMbGrantLevel3TypeId, bIsBranchLoanAccount, bForeignBankAcc, iForeignBankCurrencyId, iForeignBankPexAccId, iForeignBankLexAccId, bRevalueWithSellingRate, bPaymentsBasedTax, cBankName, cBankAccountName, cBankCode, cBankAccountNumber, cBranchName, cSepaBranchCode, cBankRefNr, accountsIBranchId, accountsDCreatedDate, accountsDModifiedDate, accountsICreatedBranchId, accountsIModifiedBranchId, accountsICreatedAgentId, accountsIModifiedAgentId, accountsIChangeSetId, accountsChecksum, ulGlSector1, ulGlSector2, ulGlSector3, ulGlSector4, ulGlSector5, ulGlSector6, ulGlSector7, ulGlSector8, ulGlSector9, ulGlSector10, ulGlCostCentre, iAttributeGroupId, xAttribute, cSbfBankAccountId);
    }
}
