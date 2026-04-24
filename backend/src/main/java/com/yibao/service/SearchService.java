package com.yibao.service;

import com.yibao.entity.Case;
import com.yibao.entity.ChineseMedicine;
import com.yibao.entity.Consumable;
import com.yibao.entity.PageResult;
import com.yibao.entity.Policy;
import com.yibao.entity.Service;
import com.yibao.entity.WesternMedicine;
import com.yibao.repository.*;
import com.yibao.util.PageUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@org.springframework.stereotype.Service
@Transactional(readOnly = true)
public class SearchService {
    
    private static final Logger logger = LoggerFactory.getLogger(SearchService.class);
    private static final int MAX_PAGE_SIZE = 50;
    private static final int DEFAULT_PAGE_SIZE = 10;

    @Autowired
    private ConsumableRepository consumableRepository;
    
    @Autowired
    private ChineseMedicineRepository chineseMedicineRepository;
    
    @Autowired
    private WesternMedicineRepository westernMedicineRepository;
    
    @Autowired
    private PolicyRepository policyRepository;
    
    @Autowired
    private CaseRepository caseRepository;
    
    @Autowired
    private ServiceRepository serviceRepository;

    public Map<String, Object> search(String keyword) {
        long startTime = System.currentTimeMillis();
        logger.info("开始搜索, 关键词: {}", keyword);
        
        Map<String, Object> result = new LinkedHashMap<>();
        
        if (isBlank(keyword)) {
            logger.warn("搜索关键词为空");
            putEmptyResults(result);
            return result;
        }
        
        try {
            result.put("consumables", consumableRepository.searchByKeyword(keyword));
            result.put("chineseMedicines", chineseMedicineRepository.searchByKeyword(keyword));
            result.put("westernMedicines", westernMedicineRepository.searchByKeyword(keyword));
            result.put("policies", policyRepository.searchByKeyword(keyword));
            result.put("cases", caseRepository.searchByKeyword(keyword));
            result.put("services", serviceRepository.searchByKeyword(keyword));
            
            long endTime = System.currentTimeMillis();
            logger.info("搜索完成, 耗时: {}ms", (endTime - startTime));
            
        } catch (Exception e) {
            logger.error("搜索过程出错", e);
            throw new RuntimeException("搜索服务异常: " + e.getMessage(), e);
        }
        
        return result;
    }

    public Map<String, PageResult<?>> searchWithPagination(String keyword, int page, int pageSize) {
        long startTime = System.currentTimeMillis();
        
        // 参数校验和规范化
        page = PageUtil.validatePageNumber(page);
        pageSize = PageUtil.validatePageSize(pageSize, MAX_PAGE_SIZE, DEFAULT_PAGE_SIZE);
        
        logger.info("开始分页搜索, 关键词: {}, 页码: {}, 每页条数: {}", keyword, page, pageSize);
        
        Map<String, PageResult<?>> result = new LinkedHashMap<>();
        
        if (isBlank(keyword)) {
            logger.warn("搜索关键词为空");
            putEmptyPaginatedResults(result, page, pageSize);
            return result;
        }
        
        try {
            Pageable pageable = PageRequest.of(page - 1, pageSize);

            // 使用数据库级分页查询（性能优化核心）
            Page<Consumable> consumablePage = consumableRepository.searchByKeyword(keyword, pageable);
            Page<ChineseMedicine> chineseMedicinePage = chineseMedicineRepository.searchByKeyword(keyword, pageable);
            Page<WesternMedicine> westernMedicinePage = westernMedicineRepository.searchByKeyword(keyword, pageable);
            Page<Policy> policyPage = policyRepository.searchByKeyword(keyword, pageable);
            Page<Case> casePage = caseRepository.searchByKeyword(keyword, pageable);
            Page<Service> servicePage = serviceRepository.searchByKeyword(keyword, pageable);

            // 转换为统一的PageResult格式
            result.put("consumables", PageUtil.convertToPageResult(consumablePage));
            result.put("chineseMedicines", PageUtil.convertToPageResult(chineseMedicinePage));
            result.put("westernMedicines", PageUtil.convertToPageResult(westernMedicinePage));
            result.put("policies", PageUtil.convertToPageResult(policyPage));
            result.put("cases", PageUtil.convertToPageResult(casePage));
            result.put("services", PageUtil.convertToPageResult(servicePage));

            long endTime = System.currentTimeMillis();
            logger.info("分页搜索完成, 耗时: {}ms, 总记录数统计: consumables={}, chineseMedicines={}, westernMedicines={}, policies={}, cases={}, services={}",
                (endTime - startTime),
                consumablePage.getTotalElements(),
                chineseMedicinePage.getTotalElements(),
                westernMedicinePage.getTotalElements(),
                policyPage.getTotalElements(),
                casePage.getTotalElements(),
                servicePage.getTotalElements()
            );
            
        } catch (Exception e) {
            logger.error("分页搜索过程出错, 关键词: {}", keyword, e);
            throw new RuntimeException("搜索服务异常: " + e.getMessage(), e);
        }
        
        return result;
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    private void putEmptyResults(Map<String, Object> result) {
        result.put("consumables", Collections.emptyList());
        result.put("chineseMedicines", Collections.emptyList());
        result.put("westernMedicines", Collections.emptyList());
        result.put("policies", Collections.emptyList());
        result.put("cases", Collections.emptyList());
        result.put("services", Collections.emptyList());
    }

    private void putEmptyPaginatedResults(Map<String, PageResult<?>> result, int page, int pageSize) {
        result.put("consumables", PageUtil.createEmptyPageResult(page, pageSize));
        result.put("chineseMedicines", PageUtil.createEmptyPageResult(page, pageSize));
        result.put("westernMedicines", PageUtil.createEmptyPageResult(page, pageSize));
        result.put("policies", PageUtil.createEmptyPageResult(page, pageSize));
        result.put("cases", PageUtil.createEmptyPageResult(page, pageSize));
        result.put("services", PageUtil.createEmptyPageResult(page, pageSize));
    }
}
