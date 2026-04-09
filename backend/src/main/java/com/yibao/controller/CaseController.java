package com.yibao.controller;

import com.yibao.entity.Case;
import com.yibao.service.CaseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/case")
@Api(tags = "病例管理")
@CrossOrigin(origins = "*")
public class CaseController {
    
    @Autowired
    private CaseService caseService;
    
    @GetMapping
    @ApiOperation("获取所有病例")
    public List<Case> getAllCases() {
        return caseService.getAllCases();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取病例")
    public Case getCaseById(@PathVariable Long id) {
        return caseService.getCaseById(id);
    }
    
    @PostMapping
    @ApiOperation("添加病例")
    public Case addCase(@RequestBody Case caseEntity) {
        return caseService.saveCase(caseEntity);
    }
    
    @PutMapping
    @ApiOperation("更新病例")
    public Case updateCase(@RequestBody Case caseEntity) {
        return caseService.saveCase(caseEntity);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除病例")
    public void deleteCase(@PathVariable Long id) {
        caseService.deleteCase(id);
    }
}
