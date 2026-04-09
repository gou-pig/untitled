package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "services")
public class Service {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String serviceCode;
    private String serviceName;
    private String serviceCategory;
    private Double servicePrice;
    private String medicalInsurancePaymentType;
    private Double medicalInsurancePaymentStandard;
    private String remark;
}
