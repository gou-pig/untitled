package com.yibao.repository;

import com.yibao.entity.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    
    @Query("SELECT s FROM Service s WHERE " +
           "s.serviceName LIKE %:keyword% OR " +
           "s.serviceCode LIKE %:keyword% OR " +
           "s.serviceCategory LIKE %:keyword%")
    List<Service> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT s FROM Service s WHERE " +
           "s.serviceName LIKE %:keyword% OR " +
           "s.serviceCode LIKE %:keyword% OR " +
           "s.serviceCategory LIKE %:keyword%")
    Page<Service> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
