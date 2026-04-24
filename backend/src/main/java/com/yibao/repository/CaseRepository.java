package com.yibao.repository;

import com.yibao.entity.Case;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CaseRepository extends JpaRepository<Case, Long> {
    
    @Query("SELECT c FROM Case c WHERE " +
           "c.caseNumber LIKE %:keyword% OR " +
           "c.patientName LIKE %:keyword% OR " +
           "c.diagnosisResult LIKE %:keyword% OR " +
           "c.treatmentPlan LIKE %:keyword%")
    List<Case> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT c FROM Case c WHERE " +
           "c.caseNumber LIKE %:keyword% OR " +
           "c.patientName LIKE %:keyword% OR " +
           "c.diagnosisResult LIKE %:keyword% OR " +
           "c.treatmentPlan LIKE %:keyword%")
    Page<Case> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
