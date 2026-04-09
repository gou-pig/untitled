package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "western_medicines")
public class WesternMedicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String medicineCode;
    private String registeredName;
    private String commercialName;
    private String registeredDosageForm;
    private String actualDosageForm;
    private String registeredSpecification;
    private String actualSpecification;
    private String packagingMaterial;
    private Integer minimumPackagingQuantity;
    private String minimumPreparationUnit;
    private String minimumPackagingUnit;
    private String medicineEnterprise;
    private String marketingHolder;
    private String approvalNumber;
    private String originalApprovalNumber;
    private String medicineStandardCode;
    private String repackagingEnterpriseName;
    private String productionEnterprise;
    private String marketStatus;
    private String medicalInsuranceMedicineName;
    private String category2025;
    private String medicalInsuranceDosageForm;
    private String number;
    private String remark;
    private Double medicalInsurancePaymentStandard;
    private String dualChannelManagementMedicine;
}
