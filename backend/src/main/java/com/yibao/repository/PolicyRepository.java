package com.yibao.repository;

import com.yibao.entity.Policy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    
    @Query("SELECT p FROM Policy p WHERE " +
           "p.policyName LIKE %:keyword% OR " +
           "p.projectName LIKE %:keyword% OR " +
           "p.policyNumber LIKE %:keyword% OR " +
           "p.policyContent LIKE %:keyword%")
    List<Policy> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT p FROM Policy p WHERE " +
           "p.policyName LIKE %:keyword% OR " +
           "p.projectName LIKE %:keyword% OR " +
           "p.policyNumber LIKE %:keyword% OR " +
           "p.policyContent LIKE %:keyword%")
    Page<Policy> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
