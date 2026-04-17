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
    
    @Column(name = "药品代码")
    private String medicineCode;
    
    @Column(name = "原药品代码")
    private String originalMedicineCode;
    
    @Column(name = "数据来源")
    private String dataSource;
    
    @Column(name = "注册名称")
    private String registeredName;
    
    @Column(name = "商品名称")
    private String commercialName;
    
    @Column(name = "注册剂型")
    private String registeredDosageForm;
    
    @Column(name = "实际剂型")
    private String actualDosageForm;
    
    @Column(name = "注册规格")
    private String registeredSpecification;
    
    @Column(name = "实际规格")
    private String actualSpecification;
    
    @Column(name = "包装材质")
    private String packagingMaterial;
    
    @Column(name = "最小包装数量")
    private Integer minimumPackagingQuantity;
    
    @Column(name = "最小制剂单位")
    private String minimumPreparationUnit;
    
    @Column(name = "最小包装单位")
    private String minimumPackagingUnit;
    
    @Column(name = "药品企业")
    private String medicineEnterprise;
    
    @Column(name = "上市药品持有人")
    private String marketingHolder;
    
    @Column(name = "批准文号")
    private String approvalNumber;
    
    @Column(name = "原批准文号")
    private String originalApprovalNumber;
    
    @Column(name = "药品本位码")
    private String medicineStandardCode;
    
    @Column(name = "分包装企业名称")
    private String repackagingEnterpriseName;
    
    @Column(name = "生产企业")
    private String productionEnterprise;
    
    @Column(name = "市场状态")
    private String marketStatus;
    
    @Column(name = "医保药品名称")
    private String medicalInsuranceMedicineName;
    
    @Column(name = "二0二五版甲乙类")
    private String category2025;
    
    @Column(name = "医保剂型")
    private String medicalInsuranceDosageForm;
    
    @Column(name = "编号")
    private String number;
    
    @Column(name = "备注")
    private String remark;
    
    @Column(name = "医保支付标准")
    private Double medicalInsurancePaymentStandard;
    
    @Column(name = "双通道管理药品")
    private String dualChannelManagementMedicine;
    
    @Column(name = "是否国谈药")
    private String isNationalTalkMedicine;
}
