package com.fireandfantasy.api.recipe;

public record CreateRecipeRequest(
    String title,
    String slug,
    String world,
    String content,
    String imageUrl
    ) {
}
