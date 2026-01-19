package com.leadicon.dto;

import java.util.List;

public class RuleGroup implements RuleNode {
    private String condition; 
    private List<RuleNode> rules;

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public List<RuleNode> getRules() {
        return rules;
    }

    public void setRules(List<RuleNode> rules) {
        this.rules = rules;
    }
}
