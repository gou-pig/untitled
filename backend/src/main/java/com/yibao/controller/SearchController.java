package com.yibao.controller;

import com.yibao.entity.PageResult;
import com.yibao.service.SearchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Api(tags = "搜索接口")
@CrossOrigin(origins = "*", maxAge = 3600)
public class SearchController {

    private static final Logger logger = LoggerFactory.getLogger(SearchController.class);

    @Autowired
    private SearchService searchService;

    @GetMapping("/search")
    @ApiOperation("根据关键词搜索（支持分页）")
    public ResponseEntity<Map<String, PageResult<?>>> search(
            @ApiParam(value = "搜索关键词", required = true) 
            @RequestParam String keyword,
            
            @ApiParam(value = "页码（从1开始）", defaultValue = "1") 
            @RequestParam(defaultValue = "1") int page,
            
            @ApiParam(value = "每页条数（最大50）", defaultValue = "10") 
            @RequestParam(defaultValue = "10") int pageSize) {
        
        logger.info("接收搜索请求: keyword={}, page={}, pageSize={}", keyword, page, pageSize);
        
        Map<String, PageResult<?>> result = searchService.searchWithPagination(keyword, page, pageSize);
        
        return ResponseEntity.ok(result);
    }
}
