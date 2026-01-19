package com.leadicon.controller;

import com.leadicon.dto.RuleGroup;
import com.leadicon.dto.Transaction;
import com.leadicon.service.RuleEngineService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class RuleController {

    private final RuleEngineService service;

    public RuleController(RuleEngineService service) {
        this.service = service;
    }


    @PostMapping("/rules")
    public String addRules(@RequestBody RuleGroup ruleGroup) {
        service.saveRules(ruleGroup);
        return "Rules saved successfully";
    }


    @GetMapping("/rules")
    public RuleGroup getRules() {
        return service.getRules();
    }


    @PostMapping("/evaluate")
    public List<Transaction> evaluate(@RequestBody List<Transaction> transactions) {
        return service.evaluate(transactions);
    }
}
