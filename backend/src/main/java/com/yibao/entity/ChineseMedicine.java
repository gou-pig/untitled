package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "chinese_medicines")
public class ChineseMedicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String chineseMedicineCode;
    private String chineseMedicineName;
    private String specification;
    private String packageSpecification;
    private String chineseMedicineStandard;
    private String executionStandard;
    private String shelfLife;
    private String minimumPricingUnit;
    private String adverseReactionMonitoring;
    private String listingFilingNumber;
    private String listingFilingDate;
    private String listingFilingStatus;
    private String listingFilingProvince;
    private String manufacturer;
    private String productionAddress;
    private String salesProvinces;
    private String chineseHerbalPieceCode;
    private String chineseHerbalPieceName;
    private String chineseHerbalPieceStandard;
    private String medicalInsurancePaymentType;
    private String historicalVersionCode;
    private Double medicalInsurancePaymentStandard;
}
