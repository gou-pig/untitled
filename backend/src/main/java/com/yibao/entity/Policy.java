package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@Table(name = "policies")
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String policyNumber;
    private String policyName;
    private String financialClassification;
    private String nationalProjectCode;
    private String projectCode;
    private String projectName;
    private String projectNameEnglish;
    private String projectConnotation;
    private String requiredConsumables;
    private String optionalConsumables;
    private String lowValueConsumablesGrade;
    private String basicManpowerConsumption;
    private String technicalDifficulty;
    private String riskLevel;
    private String humanResourceConsumption;
    private String serviceOutput;
    private String excludedContent;
    private String priceComposition;
    private String additionalCharges;
    private String extensionItems;
    private String pricingUnit;
    private Double price;
    private String pricingInstructions;
    private String medicalInsuranceAttribute;
    private String specialCaseAdjustmentCoefficient;
    private String chargeBillClassification;
    private String accountingSubjectClassification;
    private String medicalRecordCostClassification;
    private Date releaseDate;
    private Date effectiveDate;
    private String policyContent;
    private String applicableScope;
    private String remark;
}
