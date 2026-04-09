package com.yibao.controller;

import com.yibao.service.SearchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Api(tags = "搜索接口")
@CrossOrigin(origins = "*")
public class SearchController {
    
    @Autowired
    private SearchService searchService;
    
    @GetMapping("/search")
    @ApiOperation("根据关键词搜索")
    public Map<String, Object> search(@RequestParam String keyword) {
        return searchService.search(keyword);
    }
}
