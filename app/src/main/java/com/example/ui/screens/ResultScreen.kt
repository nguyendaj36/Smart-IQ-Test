package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.AchievementEntity
import com.example.data.model.AppLanguage
import com.example.data.model.IqScoreCalculator
import com.example.data.repository.ReviewedAnswerItem
import com.example.ui.components.AiTutorBottomSheet
import com.example.ui.components.CognitiveRadarChart
import com.example.ui.components.IqScoreGauge
import com.example.ui.components.IqVisualDiagram
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.MonoFontFamily
import com.example.ui.viewmodel.ResultViewModel
import kotlin.math.roundToInt

@Composable
fun ResultScreen(
    attemptId: Long,
    newlyUnlockedBadges: List<AchievementEntity>,
    viewModel: ResultViewModel,
    strings: AppStrings,
    onBack: () -> Unit,
    onGoHome: () -> Unit
) {
    val resultState by viewModel.resultState.collectAsStateWithLifecycle()
    val aiState by viewModel.aiState.collectAsStateWithLifecycle()

    var filterMode by remember { mutableIntStateOf(0) } // 0=All, 1=Wrong, 2=Correct
    var activeAiItem by remember { mutableStateOf<ReviewedAnswerItem?>(null) }

    LaunchedEffect(attemptId) {
        viewModel.loadAttempt(attemptId)
    }

    activeAiItem?.let { item ->
        AiTutorBottomSheet(
            question = item.question,
            selectedOptionIndex = item.selectedIndex.takeIf { it >= 0 },
            aiState = aiState,
            strings = strings,
            onRequestExplanation = { customPrompt ->
                viewModel.requestAiExplanation(
                    question = item.question,
                    selectedOptionIndex = item.selectedIndex.takeIf { it >= 0 },
                    userPrompt = customPrompt,
                    language = strings.lang
                )
            },
            onDismiss = {
                activeAiItem = null
                viewModel.resetAiState()
            }
        )
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button_desc)
                    )
                }
                Text(
                    text = strings.resultTitle,
                    style = MaterialTheme.typography.titleMedium
                )
                IconButton(
                    onClick = onGoHome,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("result_home_btn")
                ) {
                    Icon(Icons.Filled.Home, contentDescription = strings.navHome)
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            when {
                resultState.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                resultState.errorMessage != null || resultState.detail == null -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(resultState.errorMessage ?: "Error", color = MaterialTheme.colorScheme.error)
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = onGoHome) { Text(strings.navHome) }
                    }
                }
                else -> {
                    val detail = resultState.detail!!
                    val attempt = detail.attempt
                    val classification = IqScoreCalculator.classify(attempt.iqScore)
                    val filteredItems = remember(detail.items, filterMode) {
                        when (filterMode) {
                            1 -> detail.items.filter { !it.isCorrect }
                            2 -> detail.items.filter { it.isCorrect }
                            else -> detail.items
                        }
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 680.dp)
                            .navigationBarsPadding(),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // IQ Gauge & Classification Hero Card
                        item {
                            Surface(
                                shape = RoundedCornerShape(24.dp),
                                color = MaterialTheme.colorScheme.surface,
                                tonalElevation = 2.dp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(24.dp))
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = if (strings.lang == AppLanguage.VI) attempt.titleVi else attempt.titleEn,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    IqScoreGauge(
                                        iqScore = attempt.iqScore,
                                        tierLabel = classification.title(strings.lang)
                                    )
                                    Text(
                                        text = classification.description(strings.lang),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        ResultKpiBox(
                                            label = strings.accuracyLabel,
                                            value = "${attempt.correctCount}/${attempt.totalQuestions} (${attempt.accuracyPercent}%)",
                                            modifier = Modifier.weight(1f)
                                        )
                                        ResultKpiBox(
                                            label = strings.durationLabel,
                                            value = formatSeconds(attempt.durationSec),
                                            modifier = Modifier.weight(1f)
                                        )
                                        ResultKpiBox(
                                            label = strings.percentileLabel,
                                            value = "Top ${100 - classification.percentile}%",
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Newly Unlocked Badges Celebration
                        if (newlyUnlockedBadges.isNotEmpty()) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                Icons.Filled.EmojiEvents,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.secondary
                                            )
                                            Text(
                                                text = strings.t("Mở khóa huy hiệu mới!", "New Achievement Unlocked!"),
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                        newlyUnlockedBadges.forEach { badge ->
                                            Text(
                                                text = "• ${if (strings.lang == AppLanguage.VI) badge.titleVi else badge.titleEn}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // 6-Domain Breakdown Radar & Bars
                        if (detail.topicBreakdown.isNotEmpty()) {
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
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = strings.domainBreakdown,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        if (detail.topicBreakdown.size >= 3) {
                                            val ratios = detail.topicBreakdown.mapValues { (_, pair) ->
                                                if (pair.second == 0) 0f else pair.first.toFloat() / pair.second.toFloat()
                                            }
                                            CognitiveRadarChart(
                                                topicAccuracies = ratios,
                                                language = strings.lang
                                            )
                                        }
                                        detail.topicBreakdown.forEach { (topic, pair) ->
                                            val pct = if (pair.second == 0) 0 else ((pair.first.toFloat() / pair.second) * 100f).roundToInt()
                                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(topic.label(strings.lang), style = MaterialTheme.typography.bodySmall)
                                                    Text(
                                                        "${pair.first}/${pair.second} ($pct%)",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = topic.accentColor
                                                    )
                                                }
                                                LinearProgressIndicator(
                                                    progress = { pct / 100f },
                                                    color = topic.accentColor,
                                                    trackColor = topic.accentColor.copy(alpha = 0.16f),
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .height(6.dp)
                                                        .clip(RoundedCornerShape(4.dp))
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Answer Review Header & Filters
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = strings.answerReview,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FilterChip(
                                        selected = filterMode == 0,
                                        onClick = { filterMode = 0 },
                                        label = { Text("${strings.filterAll} (${detail.items.size})") }
                                    )
                                    FilterChip(
                                        selected = filterMode == 1,
                                        onClick = { filterMode = 1 },
                                        label = { Text("${strings.filterWrong} (${detail.items.count { !it.isCorrect }})") }
                                    )
                                    FilterChip(
                                        selected = filterMode == 2,
                                        onClick = { filterMode = 2 },
                                        label = { Text("${strings.filterCorrect} (${detail.items.count { it.isCorrect }})") }
                                    )
                                }
                            }
                        }

                        itemsIndexed(filteredItems, key = { idx, it -> "${it.question.id}_$idx" }) { idx, item ->
                            AnswerReviewCard(
                                index = idx + 1,
                                item = item,
                                strings = strings,
                                onAskAi = {
                                    viewModel.resetAiState()
                                    activeAiItem = item
                                }
                            )
                        }

                        item { Spacer(Modifier.height(16.dp)) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultKpiBox(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            Text(
                text = value,
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun AnswerReviewCard(
    index: Int,
    item: ReviewedAnswerItem,
    strings: AppStrings,
    onAskAi: () -> Unit
) {
    val q = item.question
    val options = q.options(strings.lang)
    val statusColor = if (item.isCorrect) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, statusColor.copy(alpha = 0.4f), RoundedCornerShape(18.dp))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (item.isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Error,
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "${strings.t("Câu", "Q")} $index",
                        style = MaterialTheme.typography.titleSmall,
                        color = statusColor
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SmallTag(q.topic.label(strings.lang), q.topic.accentColor)
                    SmallTag(q.difficulty.label(strings.lang), q.difficulty.accentColor)
                }
            }

            Text(
                text = q.prompt(strings.lang),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )

            q.visualSpec?.let { spec ->
                IqVisualDiagram(visualSpec = spec)
            }

            // User vs Correct Answer summary
            val correctLetter = ('A' + q.correctIndex)
            val correctText = options.getOrNull(q.correctIndex).orEmpty()
            val userText = if (item.selectedIndex in options.indices) {
                "${('A' + item.selectedIndex)}. ${options[item.selectedIndex]}"
            } else {
                strings.t("Chưa trả lời", "Unanswered")
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "${strings.t("Bạn chọn", "Your answer")}: $userText",
                    style = MaterialTheme.typography.bodyMedium,
                    color = statusColor,
                    fontWeight = FontWeight.SemiBold
                )
                if (!item.isCorrect) {
                    Text(
                        text = "${strings.t("Đáp án đúng", "Correct answer")}: $correctLetter. $correctText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            // Built-in offline explanation
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = strings.explanationTitle,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    Text(
                        text = q.explanation(strings.lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Optional AI Tutor deep explanation trigger
            FilledTonalButton(
                onClick = onAskAi,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("ask_ai_explain_btn_${q.id}")
            ) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(strings.askAiTutor)
            }
        }
    }
}
