package com.leadicon.service;

import com.leadicon.Exception.RuleSaveException;
import com.leadicon.dto.RuleGroup;
import com.leadicon.dto.RuleItem;
import com.leadicon.dto.RuleNode;
import com.leadicon.dto.Transaction;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Service
public class RuleEngineService {

    private RuleGroup ruleGroup;

    private static final List<String> SUPPORTED_OPERATORS =
            List.of("equal", "greater", "less");


    public void saveRules(RuleGroup group) {

        if (group == null || group.getRules() == null || group.getRules().isEmpty()) {
            throw new RuleSaveException("Rule group or rules cannot be empty");
        }

        validateRuleGroup(group);

        this.ruleGroup = group;
    }

    private void validateRuleGroup(RuleGroup group) {
        for (RuleNode node : group.getRules()) {
            if (node instanceof RuleItem rule) {
                if (!SUPPORTED_OPERATORS.contains(rule.getOperator())) {
                    throw new RuleSaveException(
                            "Invalid operator: " + rule.getOperator() +
                                    ". Supported operators: " + SUPPORTED_OPERATORS
                    );
                }
                if (rule.getField() == null || rule.getField().isEmpty()) {
                    throw new RuleSaveException("Rule field cannot be empty");
                }
                if (rule.getValue() == null) {
                    throw new RuleSaveException("Rule value cannot be null");
                }
            } else if (node instanceof RuleGroup nestedGroup) {
                if (nestedGroup.getRules() == null || nestedGroup.getRules().isEmpty()) {
                    throw new RuleSaveException("Nested rule group cannot be empty");
                }
                validateRuleGroup(nestedGroup);
            }
        }
    }

    public RuleGroup getRules() {
        return ruleGroup;
    }


    public List<Transaction> evaluate(List<Transaction> transactions) {
        List<Transaction> matched = new ArrayList<>();

        if (ruleGroup == null) return matched;

        for (Transaction tx : transactions) {
            if (evaluateRuleGroup(ruleGroup, tx)) {
                matched.add(tx);
            }
        }
        return matched;
    }

    private boolean evaluateRuleGroup(RuleNode node, Transaction tx) {
        if (node instanceof RuleItem rule) {
            return evaluateRule(rule, tx);
        } else if (node instanceof RuleGroup group) {
            boolean isAnd = group.getCondition().equalsIgnoreCase("and");
            boolean result = isAnd;

            for (RuleNode child : group.getRules()) {
                boolean childResult = evaluateRuleGroup(child, tx);

                if (isAnd) {
                    result = result && childResult;
                    if (!result) return false;
                } else {
                    result = result || childResult;
                    if (result) return true;
                }
            }
            return result;
        }
        return false;
    }



    private boolean evaluateRule(RuleItem rule, Transaction tx) {
        try {
            Field field = Transaction.class.getDeclaredField(rule.getField());
            field.setAccessible(true);
            Object fieldValue = field.get(tx);

            switch (rule.getOperator()) {
                case "equal":
                    return fieldValue.toString().equals(rule.getValue().toString());
                case "greater":
                    return Double.parseDouble(fieldValue.toString()) >
                            Double.parseDouble(rule.getValue().toString());
                case "less":
                    return Double.parseDouble(fieldValue.toString()) <
                            Double.parseDouble(rule.getValue().toString());
                default:
                    throw new UnsupportedOperationException("Unsupported operator: " + rule.getOperator());
            }
        } catch (Exception e) {
            throw new UnsupportedOperationException("Invalid rule configuration for field: " + rule.getField());
        }
    }
}
