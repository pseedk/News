package ru.pvkovalev.news.data.mapper

import ru.pvkovalev.news.domain.entity.RefreshConfig
import ru.pvkovalev.news.domain.entity.Settings

fun Settings.toRefreshConfig(): RefreshConfig {
    return RefreshConfig(
        language = language,
        interval = interval,
        wifiOnly = wifiOnly
    )
}