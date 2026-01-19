package com.leadicon.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "nodeType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = RuleGroup.class, name = "group"),
        @JsonSubTypes.Type(value = RuleItem.class, name = "rule")
})
public interface RuleNode {
}


