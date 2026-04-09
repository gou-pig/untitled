package com.yibao.controller;

import com.yibao.entity.Policy;
import com.yibao.service.PolicyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/policy")
@Api(tags = "政策管理")
@CrossOrigin(origins = "*")
public class PolicyController {
    
    @Autowired
    private PolicyService policyService;
    
    @GetMapping
    @ApiOperation("获取所有政策")
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }
    
    @GetMapping("/{id}")
    @ApiOperation("根据ID获取政策")
    public Policy getPolicyById(@PathVariable Long id) {
        return policyService.getPolicyById(id);
    }
    
    @PostMapping
    @ApiOperation("添加政策")
    public Policy addPolicy(@RequestBody Policy policy) {
        return policyService.savePolicy(policy);
    }
    
    @PutMapping
    @ApiOperation("更新政策")
    public Policy updatePolicy(@RequestBody Policy policy) {
        return policyService.savePolicy(policy);
    }
    
    @DeleteMapping("/{id}")
    @ApiOperation("删除政策")
    public void deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
    }
}
