package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "consumables")
public class Consumable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String productId;
    private String goodsId;
    private String regcardId;
    private String medicalInsuranceCode;
    private String firstCategory;
    private String secondCategory;
    private String thirdCategory;
    private String medicalInsuranceName;
    private String material;
    private String feature;
    private String registrationNumber;
    private String originalRegistrationNumber;
    private String registrationProductName;
    private String singleProductName;
    private String consumableEnterprise;
    private String registrant;
    private String specification;
    private String model;
    private String udi;
    private String original27Code;
    private String originalCodeStatus;
    private String new27Code;
    private String type;
    private String origin;
    private String medicalInsurancePaymentType;
    private Double medicalInsurancePaymentStandard;
    private String remark;
    private String updateContent;
}
