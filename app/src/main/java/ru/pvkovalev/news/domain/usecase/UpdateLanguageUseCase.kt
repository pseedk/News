package ru.pvkovalev.news.domain.usecase

import ru.pvkovalev.news.domain.entity.Language
import ru.pvkovalev.news.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateLanguageUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(language: Language) {
        settingsRepository.updateLanguage(language)
    }
}