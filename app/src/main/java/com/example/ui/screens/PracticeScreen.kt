package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.CustomTestRequest
import com.example.data.model.IqDifficulty
import com.example.data.model.IqQuestion
import com.example.data.model.IqTopic
import com.example.data.model.TopicStatSummary
import com.example.ui.components.IqVisualDiagram
import com.example.ui.i18n.AppStrings
import com.example.ui.viewmodel.DashboardUiState
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeScreen(
    state: DashboardUiState,
    strings: AppStrings,
    onPracticeTopic: (IqTopic) -> Unit,
    onPracticeDifficulty: (IqDifficulty) -> Unit,
    onStartRandomBank: () -> Unit,
    onOpenCustomBuilder: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilterTopic by remember { mutableStateOf<IqTopic?>(null) }
    var expandedQuestionId by remember { mutableStateOf<Int?>(null) }

    val filteredBank = remember(state.allQuestions, searchQuery, selectedFilterTopic, strings.lang) {
        state.allQuestions.filter { q ->
            val matchesTopic = selectedFilterTopic == null || q.topic == selectedFilterTopic
            val matchesQuery = searchQuery.isBlank() ||
                q.prompt(strings.lang).contains(searchQuery, ignoreCase = true) ||
                q.topic.label(strings.lang).contains(searchQuery, ignoreCase = true)
            matchesTopic && matchesQuery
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
                    Text(
                        text = strings.navPractice,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = strings.t(
                            "Luyện tập chuyên biệt theo chủ đề, độ khó hoặc tự thiết kế đề thi riêng",
                            "Train by cognitive topic, difficulty tier, or build your own custom drill"
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Custom Builder & Random Bank Banner Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onOpenCustomBuilder,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("practice_custom_builder_btn")
                    ) {
                        Icon(Icons.Filled.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(strings.t("Đề tùy chỉnh", "Custom Test"))
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(onClick = onStartRandomBank)
                            .testTag("practice_random_btn")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                Icons.Filled.Shuffle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                strings.t("Ngẫu nhiên 15 câu", "Random 15 Qs"),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // Topic Practice Section
            item {
                Text(
                    text = strings.practiceByTopic,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    state.topicStats.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { stat ->
                                TopicPracticeCard(
                                    stat = stat,
                                    strings = strings,
                                    onClick = { onPracticeTopic(stat.topic) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }

            // Difficulty Practice Section
            item {
                Text(
                    text = strings.practiceByDifficulty,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            item {
                val countsByDiff = remember(state.allQuestions) {
                    state.allQuestions.groupingBy { it.difficulty }.eachCount()
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IqDifficulty.entries.forEach { diff ->
                        val count = countsByDiff[diff] ?: 0
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .weight(1f)
                                .border(
                                    1.2.dp,
                                    diff.accentColor.copy(alpha = 0.5f),
                                    RoundedCornerShape(16.dp)
                                )
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onPracticeDifficulty(diff) }
                                .testTag("difficulty_${diff.key.lowercase()}_card")
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = diff.label(strings.lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = diff.accentColor,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$count ${strings.t("câu", "Qs")}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Question Bank Explorer
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "${strings.browseBankTitle} (${state.allQuestions.size})",
                        style = MaterialTheme.typography.titleMedium
                    )
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(strings.searchPlaceholder) },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Close, contentDescription = null)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("bank_search_input")
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        FilterChip(
                            selected = selectedFilterTopic == null,
                            onClick = { selectedFilterTopic = null },
                            label = { Text(strings.filterAll) }
                        )
                        IqTopic.entries.forEach { topic ->
                            FilterChip(
                                selected = selectedFilterTopic == topic,
                                onClick = {
                                    selectedFilterTopic = if (selectedFilterTopic == topic) null else topic
                                },
                                label = { Text(topic.label(strings.lang)) }
                            )
                        }
                    }
                }
            }

            items(filteredBank, key = { it.id }) { q ->
                BankPreviewCard(
                    question = q,
                    isExpanded = expandedQuestionId == q.id,
                    strings = strings,
                    onToggle = {
                        expandedQuestionId = if (expandedQuestionId == q.id) null else q.id
                    }
                )
            }

            item { Spacer(Modifier.height(14.dp)) }
        }
    }
}

@Composable
private fun TopicPracticeCard(
    stat: TopicStatSummary,
    strings: AppStrings,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("topic_${stat.topic.key.lowercase()}_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(stat.topic.accentColor.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = topicIcon(stat.topic),
                        contentDescription = null,
                        tint = stat.topic.accentColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Text(
                    text = "${stat.questionBankCount}Q",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = stat.topic.label(strings.lang),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = strings.t("Chính xác", "Accuracy"),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = if (stat.totalAnswered == 0) "--" else "${stat.accuracyPercent}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = stat.topic.accentColor
                    )
                }
                LinearProgressIndicator(
                    progress = { (stat.accuracyPercent / 100f).coerceIn(0f, 1f) },
                    color = stat.topic.accentColor,
                    trackColor = stat.topic.accentColor.copy(alpha = 0.15f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
            }
        }
    }
}

@Composable
private fun BankPreviewCard(
    question: IqQuestion,
    isExpanded: Boolean,
    strings: AppStrings,
    onToggle: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onToggle)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SmallTag(question.topic.label(strings.lang), question.topic.accentColor)
                    SmallTag(question.difficulty.label(strings.lang), question.difficulty.accentColor)
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "#${question.id}. ${question.prompt(strings.lang)}",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = if (isExpanded) Int.MAX_VALUE else 2
            )
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    question.visualSpec?.let { spec ->
                        IqVisualDiagram(visualSpec = spec)
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            val correctLetter = ('A' + question.correctIndex)
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "${strings.t("Đáp án đúng", "Answer")}: $correctLetter — ${question.options(strings.lang).getOrNull(question.correctIndex).orEmpty()}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                            Text(
                                text = question.explanation(strings.lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CustomTestBuilderSheet(
    strings: AppStrings,
    onDismiss: () -> Unit,
    onStartCustomTest: (CustomTestRequest) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedTopics by remember { mutableStateOf(IqTopic.entries.toSet()) }
    var selectedDifficulties by remember { mutableStateOf(IqDifficulty.entries.toSet()) }
    var questionCount by remember { mutableFloatStateOf(12f) }
    var timeLimitMinutes by remember { mutableIntStateOf(12) } // 0 = untimed
    var instantFeedback by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = strings.customTestTitle,
                style = MaterialTheme.typography.headlineSmall
            )

            // Topics multi-select
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.t("Chọn chủ đề (ít nhất 1)", "Select Topics (at least 1)"),
                    style = MaterialTheme.typography.titleSmall
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IqTopic.entries.forEach { topic ->
                        val isSelected = topic in selectedTopics
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                selectedTopics = if (isSelected && selectedTopics.size > 1) {
                                    selectedTopics - topic
                                } else {
                                    selectedTopics + topic
                                }
                            },
                            label = { Text(topic.label(strings.lang)) }
                        )
                    }
                }
            }

            // Difficulty multi-select
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.t("Độ khó câu hỏi", "Difficulty Tiers"),
                    style = MaterialTheme.typography.titleSmall
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IqDifficulty.entries.forEach { diff ->
                        val isSelected = diff in selectedDifficulties
                        FilterChip(
                            selected = isSelected,
                            onClick = {
                                selectedDifficulties = if (isSelected && selectedDifficulties.size > 1) {
                                    selectedDifficulties - diff
                                } else {
                                    selectedDifficulties + diff
                                }
                            },
                            label = { Text(diff.label(strings.lang)) }
                        )
                    }
                }
            }

            // Question count slider
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(strings.t("Số lượng câu hỏi", "Question Count"), style = MaterialTheme.typography.titleSmall)
                    Text(
                        "${questionCount.roundToInt()} ${strings.t("câu", "Qs")}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Slider(
                    value = questionCount,
                    onValueChange = { questionCount = it },
                    valueRange = 5f..50f,
                    steps = 8
                )
            }

            // Time limit selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(strings.t("Giới hạn thời gian", "Time Limit"), style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(0, 5, 10, 15, 25).forEach { mins ->
                        FilterChip(
                            selected = timeLimitMinutes == mins,
                            onClick = { timeLimitMinutes = mins },
                            label = {
                                Text(
                                    if (mins == 0) strings.t("Không giới hạn", "Untimed")
                                    else "${mins} ${strings.t("phút", "min")}"
                                )
                            }
                        )
                    }
                }
            }

            // Instant feedback toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        strings.t("Hiện lời giải ngay sau mỗi câu", "Instant Explanation Mode"),
                        style = MaterialTheme.typography.titleSmall
                    )
                    Text(
                        strings.t("Phù hợp cho chế độ tự luyện tập", "Ideal for guided practice"),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = instantFeedback,
                    onCheckedChange = { instantFeedback = it }
                )
            }

            Button(
                onClick = {
                    onStartCustomTest(
                        CustomTestRequest(
                            topics = selectedTopics,
                            difficulties = selectedDifficulties,
                            questionCount = questionCount.roundToInt(),
                            timeLimitMinutes = timeLimitMinutes,
                            instantFeedback = instantFeedback
                        )
                    )
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("launch_custom_test_btn")
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(strings.t("Bắt đầu bài kiểm tra tùy chỉnh", "Launch Custom Test"))
            }
        }
    }
}

@Composable
fun SmallTag(label: String, color: androidx.compose.ui.graphics.Color) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.14f)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

fun topicIcon(topic: IqTopic): ImageVector = when (topic) {
    IqTopic.LOGICAL -> Icons.Filled.Psychology
    IqTopic.NUMERICAL -> Icons.Filled.Calculate
    IqTopic.SPATIAL -> Icons.Filled.ViewInAr
    IqTopic.PATTERN -> Icons.Filled.GridView
    IqTopic.VERBAL -> Icons.Filled.Translate
    IqTopic.ANALYTICAL -> Icons.Filled.AccountTree
}
