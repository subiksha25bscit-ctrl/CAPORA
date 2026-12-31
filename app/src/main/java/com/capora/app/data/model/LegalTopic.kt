package com.capora.app.data.model

data class LegalTopic(
    val id: String,
    val title: String,
    val category: String,
    val summary: String,
    val keyPoints: List<String>
)
