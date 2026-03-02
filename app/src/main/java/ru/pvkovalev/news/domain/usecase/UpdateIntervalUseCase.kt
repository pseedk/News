package ru.pvkovalev.news.domain.usecase

import ru.pvkovalev.news.domain.entity.Interval
import ru.pvkovalev.news.domain.repository.SettingsRepository
import javax.inject.Inject

class UpdateIntervalUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(interval: Interval) {
        settingsRepository.updateInterval(interval.minutes)
    }
}