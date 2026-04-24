package com.yibao.repository;

import com.yibao.entity.Consumable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ConsumableRepository extends JpaRepository<Consumable, Long> {
    
    @Query("SELECT c FROM Consumable c WHERE " +
           "c.medicalInsuranceName LIKE %:keyword% OR " +
           "c.singleProductName LIKE %:keyword% OR " +
           "c.registrationProductName LIKE %:keyword% OR " +
           "c.material LIKE %:keyword% OR " +
           "c.specification LIKE %:keyword%")
    List<Consumable> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT c FROM Consumable c WHERE " +
           "c.medicalInsuranceName LIKE %:keyword% OR " +
           "c.singleProductName LIKE %:keyword% OR " +
           "c.registrationProductName LIKE %:keyword% OR " +
           "c.material LIKE %:keyword% OR " +
           "c.specification LIKE %:keyword%")
    Page<Consumable> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
