package ru.pvkovalev.news.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.pvkovalev.news.domain.entity.Language
import ru.pvkovalev.news.domain.entity.Settings

interface SettingsRepository {

    fun getSettings(): Flow<Settings>

    suspend fun updateLanguage(language: Language)

    suspend fun updateInterval(minutes: Int)

    suspend fun updateNotificationsEnabled(enabled: Boolean)

    suspend fun updateWifiOnly(wifiOnly: Boolean)
}