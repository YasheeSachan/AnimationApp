package com.example.demoapp.data.remote.api

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class OnboardingResponseDto(
    val success: Boolean,
    val data: OnboardingDataDto?
): Parcelable

@Parcelize
data class OnboardingDataDto(
    val manualBuyEducationData: ManualBuyEducationDataDto?
): Parcelable

@Parcelize
data class ManualBuyEducationDataDto(
    val toolBarText: String?,
    val introTitle: String?,
    val introSubtitle: String?,
    val educationCardList: List<CardDataDto>?,
    val saveButtonCta: SaveButtonCtaDto?,
    val ctaLottie: String?,
    val screenType: String?,
    val cohort: String?,
    val combination: String?,
    val collapseCardTiltInterval: Int?,
    val collapseExpandIntroInterval: Int?,
    val bottomToCenterTranslationInterval: Int?,
    val expandCardStayInterval: Int?,
    val seenCount: Int?,
    val actionText: String?,
    val shouldShowOnLandingPage: Boolean?,
    val toolBarIcon: String?,
    val introSubtitleIcon: String?,
    val shouldShowBeforeNavigating: Boolean?
): Parcelable

@Parcelize
data class CardDataDto(
    val image: String?,
    val collapsedStateText: String?,
    val expandStateText: String?,
    val backGroundColor: String?,
    val strokeStartColor: String?,
    val strokeEndColor: String?,
    val startGradient: String?,
    val endGradient: String?
): Parcelable

@Parcelize
data class SaveButtonCtaDto(
    val text: String?,
    val deeplink: String?,
    val backgroundColor: String?,
    val textColor: String?,
    val strokeColor: String?,
    val icon: String?,
    val order: Int?
): Parcelable
