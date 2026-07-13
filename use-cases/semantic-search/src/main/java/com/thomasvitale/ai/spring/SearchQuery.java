package com.thomasvitale.ai.spring;

import jakarta.validation.constraints.NotBlank;

public record SearchQuery(

    @NotBlank(message = "Query must not be blank")
    String query

) {
}