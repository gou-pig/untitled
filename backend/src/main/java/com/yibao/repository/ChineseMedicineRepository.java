package com.yibao.repository;

import com.yibao.entity.ChineseMedicine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChineseMedicineRepository extends JpaRepository<ChineseMedicine, Long> {
    
    @Query("SELECT cm FROM ChineseMedicine cm WHERE " +
           "cm.chineseMedicineName LIKE %:keyword% OR " +
           "cm.chineseMedicineCode LIKE %:keyword% OR " +
           "cm.manufacturer LIKE %:keyword%")
    List<ChineseMedicine> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT cm FROM ChineseMedicine cm WHERE " +
           "cm.chineseMedicineName LIKE %:keyword% OR " +
           "cm.chineseMedicineCode LIKE %:keyword% OR " +
           "cm.manufacturer LIKE %:keyword%")
    Page<ChineseMedicine> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
