package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.TestAttemptEntity
import com.example.data.model.AppLanguage
import com.example.data.model.TestMode
import com.example.ui.components.CognitiveRadarChart
import com.example.ui.components.IqTrendLineChart
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.MonoFontFamily
import com.example.ui.viewmodel.DashboardUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun StatsScreen(
    state: DashboardUiState,
    strings: AppStrings,
    onOpenAttemptDetail: (Long) -> Unit,
    onStartQuickTest: () -> Unit,
    modifier: Modifier = Modifier
) {
    var historyFilter by remember { mutableIntStateOf(0) } // 0=All, 1=IQ Exams, 2=Daily, 3=Practice

    val filteredHistory = remember(state.attempts, historyFilter) {
        when (historyFilter) {
            1 -> state.attempts.filter {
                it.mode in setOf(TestMode.QUICK.key, TestMode.STANDARD.key, TestMode.DEEP.key, TestMode.CUSTOM.key)
            }
            2 -> state.attempts.filter { it.isDailyChallenge }
            3 -> state.attempts.filter {
                it.mode in setOf(TestMode.TOPIC_PRACTICE.key, TestMode.DIFFICULTY_PRACTICE.key, TestMode.RANDOM_BANK.key)
            }
            else -> state.attempts
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(strings.statsTitle, style = MaterialTheme.typography.headlineMedium)
                    Text(
                        text = strings.t(
                            "Theo dõi biểu đồ tiến bộ IQ, điểm mạnh nhận thức và lịch sử làm bài",
                            "Track your IQ progression, cognitive domain strengths, and complete test history"
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // KPI Summary Strip
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatKpiTile(
                        label = strings.t("IQ Cao nhất", "Best IQ"),
                        value = state.bestIq?.toString() ?: "--",
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    StatKpiTile(
                        label = strings.t("IQ Trung bình", "Avg IQ"),
                        value = state.averageIq?.toString() ?: "--",
                        accent = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f)
                    )
                    StatKpiTile(
                        label = strings.t("Câu đúng", "Solved"),
                        value = state.totalSolvedCorrect.toString(),
                        accent = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // IQ Progression Chart
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(22.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.Timeline, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(strings.iqTrendTitle, style = MaterialTheme.typography.titleMedium)
                        }
                        if (state.attempts.isEmpty()) {
                            EmptyAnalyticsPlaceholder(
                                message = strings.noHistoryTip,
                                ctaLabel = strings.startQuickTest,
                                onCtaClick = onStartQuickTest
                            )
                        } else {
                            IqTrendLineChart(attempts = state.attempts)
                        }
                    }
                }
            }

            // Cognitive Domain Radar Profile
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(22.dp))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.Insights, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(strings.cognitiveProfileTitle, style = MaterialTheme.typography.titleMedium)
                        }
                        val radarMap = remember(state.topicStats) {
                            state.topicStats.associate { it.topic to (it.accuracyPercent / 100f) }
                        }
                        CognitiveRadarChart(
                            topicAccuracies = radarMap,
                            language = strings.lang
                        )
                    }
                }
            }

            // History Header & Filters
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "${strings.historyTitle} (${state.attempts.size})",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = historyFilter == 0,
                            onClick = { historyFilter = 0 },
                            label = { Text(strings.filterAll) }
                        )
                        FilterChip(
                            selected = historyFilter == 1,
                            onClick = { historyFilter = 1 },
                            label = { Text(strings.t("Bài thi", "Exams")) }
                        )
                        FilterChip(
                            selected = historyFilter == 2,
                            onClick = { historyFilter = 2 },
                            label = { Text(strings.t("Hằng ngày", "Daily")) }
                        )
                        FilterChip(
                            selected = historyFilter == 3,
                            onClick = { historyFilter = 3 },
                            label = { Text(strings.t("Luyện tập", "Practice")) }
                        )
                    }
                }
            }

            if (filteredHistory.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = strings.t("Chưa có dữ liệu trong mục này.", "No sessions recorded in this filter yet."),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(filteredHistory, key = { it.id }) { attempt ->
                    HistoryAttemptCard(
                        attempt = attempt,
                        strings = strings,
                        onClick = { onOpenAttemptDetail(attempt.id) }
                    )
                }
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

@Composable
private fun StatKpiTile(
    label: String,
    value: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineSmall,
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun HistoryAttemptCard(
    attempt: TestAttemptEntity,
    strings: AppStrings,
    onClick: () -> Unit
) {
    val dateFormatted = remember(attempt.completedAt) {
        SimpleDateFormat("dd/MM/yyyy • HH:mm", Locale.getDefault()).format(Date(attempt.completedAt))
    }
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("history_item_${attempt.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = attempt.iqScore.toString(),
                        fontFamily = MonoFontFamily,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "IQ",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = if (strings.lang == AppLanguage.VI) attempt.titleVi else attempt.titleEn,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "${attempt.correctCount}/${attempt.totalQuestions} (${attempt.accuracyPercent}%) • ${formatSeconds(attempt.durationSec)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = dateFormatted,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun EmptyAnalyticsPlaceholder(
    message: String,
    ctaLabel: String,
    onCtaClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Button(onClick = onCtaClick, shape = RoundedCornerShape(12.dp)) {
            Text(ctaLabel)
        }
    }
}
