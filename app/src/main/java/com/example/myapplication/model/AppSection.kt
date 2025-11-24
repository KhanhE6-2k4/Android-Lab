package com.example.myapplication.model

data class AppSection(
    val title: String,
    val isSponsored: Boolean,
    val apps: List<App>
)