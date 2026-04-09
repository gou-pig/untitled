package com.yibao.entity;

import lombok.Data;
import javax.persistence.*;

@Data
@Entity
@Table(name = "cases")
public class Case {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String caseNumber;
    private String patientName;
    private String gender;
    private Integer age;
    private String diagnosisResult;
    private String treatmentPlan;
    private String medicinesUsed;
    private String consumablesUsed;
    private Double medicalExpenses;
    private Double medicalInsuranceReimbursement;
    private String remark;
}
