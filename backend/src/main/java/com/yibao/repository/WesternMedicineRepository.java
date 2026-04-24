package com.yibao.repository;

import com.yibao.entity.WesternMedicine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WesternMedicineRepository extends JpaRepository<WesternMedicine, Long> {
    
    @Query("SELECT wm FROM WesternMedicine wm WHERE " +
           "wm.registeredName LIKE %:keyword% OR " +
           "wm.commercialName LIKE %:keyword% OR " +
           "wm.medicineCode LIKE %:keyword% OR " +
           "wm.medicalInsuranceMedicineName LIKE %:keyword%")
    List<WesternMedicine> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT wm FROM WesternMedicine wm WHERE " +
           "wm.registeredName LIKE %:keyword% OR " +
           "wm.commercialName LIKE %:keyword% OR " +
           "wm.medicineCode LIKE %:keyword% OR " +
           "wm.medicalInsuranceMedicineName LIKE %:keyword%")
    Page<WesternMedicine> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
