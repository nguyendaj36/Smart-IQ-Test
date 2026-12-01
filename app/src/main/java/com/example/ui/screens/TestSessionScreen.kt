package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.repository.AppSettings
import com.example.ui.components.AiTutorBottomSheet
import com.example.ui.components.IqVisualDiagram
import com.example.ui.i18n.AppStrings
import com.example.ui.theme.MonoFontFamily
import com.example.ui.viewmodel.AiTutorUiState
import com.example.ui.viewmodel.ResultViewModel
import com.example.ui.viewmodel.TestSessionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestSessionScreen(
    viewModel: TestSessionViewModel,
    aiTutorViewModel: ResultViewModel,
    settings: AppSettings,
    strings: AppStrings,
    onCompleted: (Long, List<String>) -> Unit,
    onExitPaused: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val aiState by aiTutorViewModel.aiState.collectAsStateWithLifecycle()

    var showNavigatorSheet by remember { mutableStateOf(false) }
    var showSubmitConfirm by remember { mutableStateOf(false) }
    var showExitDialog by remember { mutableStateOf(false) }
    var showAiSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadActiveSession(onCompleted = onCompleted)
    }

    BackHandler(enabled = true) {
        showExitDialog = true
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text(strings.t("Tạm dừng bài làm?", "Pause this session?")) },
            text = {
                Text(
                    strings.t(
                        "Đáp án và thời gian của bạn đã được tự động lưu. Bạn có thể quay lại tiếp tục bất kỳ lúc nào từ Trang chủ.",
                        "Your answers and timer are auto-saved locally. You can resume right where you left off from Home."
                    )
                )
            },
            confirmButton = {
                Button(onClick = {
                    showExitDialog = false
                    viewModel.saveAndPause(onExitPaused)
                }) {
                    Text(strings.t("Lưu & Thoát", "Save & Exit"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(strings.t("Tiếp tục làm", "Keep Going"))
                }
            }
        )
    }

    if (showSubmitConfirm) {
        val unanswered = (state.questions.size - state.answeredCount).coerceAtLeast(0)
        AlertDialog(
            onDismissRequest = { showSubmitConfirm = false },
            title = { Text(strings.t("Nộp bài & Chấm điểm?", "Submit & Grade Test?")) },
            text = {
                Text(
                    if (unanswered > 0) {
                        strings.t(
                            "Bạn còn $unanswered câu chưa chọn đáp án. Bạn vẫn muốn nộp bài ngay bây giờ?",
                            "You still have $unanswered unanswered question(s). Submit now anyway?"
                        )
                    } else {
                        strings.t(
                            "Bạn đã hoàn thành toàn bộ ${state.questions.size} câu hỏi. Sẵn sàng xem phân tích IQ?",
                            "All ${state.questions.size} questions answered! Ready to see your IQ analysis?"
                        )
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSubmitConfirm = false
                        viewModel.submitSession(settings.soundEnabled, settings.vibrationEnabled)
                    },
                    modifier = Modifier.testTag("confirm_submit_btn")
                ) {
                    Text(strings.submitTest)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSubmitConfirm = false }) {
                    Text(strings.t("Xem lại", "Review"))
                }
            }
        )
    }

    val currentQuestion = state.currentQuestion
    val selectedOption = currentQuestion?.let { state.selectedAnswers[it.id] }
    val isCurrentFlagged = currentQuestion != null && currentQuestion.id in state.flaggedQuestionIds

    if (showAiSheet && currentQuestion != null) {
        AiTutorBottomSheet(
            question = currentQuestion,
            selectedOptionIndex = selectedOption,
            aiState = aiState,
            strings = strings,
            onRequestExplanation = { customPrompt ->
                aiTutorViewModel.requestAiExplanation(
                    question = currentQuestion,
                    selectedOptionIndex = selectedOption,
                    userPrompt = customPrompt,
                    language = strings.lang
                )
            },
            onDismiss = {
                showAiSheet = false
                aiTutorViewModel.resetAiState()
            }
        )
    }

    if (showNavigatorSheet) {
        ModalBottomSheet(onDismissRequest = { showNavigatorSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = strings.t(
                        "Danh sách câu hỏi (${state.answeredCount}/${state.questions.size})",
                        "Question Map (${state.answeredCount}/${state.questions.size})"
                    ),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(12.dp))
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(52.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(260.dp)
                ) {
                    items(state.questions.size) { index ->
                        val q = state.questions[index]
                        val answered = state.selectedAnswers.containsKey(q.id)
                        val flagged = q.id in state.flaggedQuestionIds
                        val isCurrent = index == state.currentIndex
                        val bg = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            answered -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainer
                        }
                        val fg = when {
                            isCurrent -> MaterialTheme.colorScheme.onPrimary
                            answered -> MaterialTheme.colorScheme.onPrimaryContainer
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(bg)
                                .border(
                                    width = if (flagged) 2.dp else 1.dp,
                                    color = if (flagged) MaterialTheme.colorScheme.secondary else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable {
                                    viewModel.goToIndex(index)
                                    showNavigatorSheet = false
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${index + 1}",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = fg
                            )
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
            }
        }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = { showExitDialog = true },
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_button_desc)
                        )
                    }

                    // Timer pill
                    val isLowTime = state.isTimed && settings.showTimerWarning && state.remainingSeconds in 1..60
                    Surface(
                        shape = CircleShape,
                        color = if (isLowTime) MaterialTheme.colorScheme.errorContainer
                        else MaterialTheme.colorScheme.surfaceContainer
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                Icons.Filled.Timer,
                                contentDescription = null,
                                tint = if (isLowTime) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = formatSeconds(if (state.isTimed) state.remainingSeconds else state.elapsedSeconds),
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = if (isLowTime) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (currentQuestion != null) {
                            IconButton(
                                onClick = { viewModel.toggleFlag(currentQuestion.id) },
                                modifier = Modifier.minimumInteractiveComponentSize()
                            ) {
                                Icon(
                                    imageVector = if (isCurrentFlagged) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                    contentDescription = stringResource(R.string.flag_question_desc),
                                    tint = if (isCurrentFlagged) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        IconButton(
                            onClick = { showNavigatorSheet = true },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("open_navigator_btn")
                        ) {
                            Icon(
                                Icons.Filled.GridView,
                                contentDescription = stringResource(R.string.navigator_button_desc)
                            )
                        }
                    }
                }

                // Linear progress indicator
                val progress = if (state.questions.isNotEmpty()) {
                    (state.currentIndex + 1).toFloat() / state.questions.size.toFloat()
                } else 0f
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        },
        bottomBar = {
            if (!state.isLoading && state.questions.isNotEmpty()) {
                Surface(
                    tonalElevation = 3.dp,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.previousQuestion() },
                            enabled = state.currentIndex > 0,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("prev_question_btn")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(strings.prevQuestion)
                        }

                        val isLast = state.currentIndex >= state.questions.lastIndex
                        Button(
                            onClick = {
                                if (isLast) showSubmitConfirm = true else viewModel.nextQuestion()
                            },
                            enabled = !state.isSubmitting,
                            shape = RoundedCornerShape(14.dp),
                            colors = if (isLast) {
                                ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.tertiary,
                                    contentColor = MaterialTheme.colorScheme.onTertiary
                                )
                            } else {
                                ButtonDefaults.buttonColors()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag(if (isLast) "submit_test_btn" else "next_question_btn")
                        ) {
                            Text(if (isLast) strings.submitTest else strings.nextQuestion)
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                if (isLast) Icons.Filled.DoneAll else Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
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
                state.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                state.errorMessage != null -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(state.errorMessage.orEmpty(), color = MaterialTheme.colorScheme.error)
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = onExitPaused) { Text(strings.navHome) }
                    }
                }
                currentQuestion != null -> {
                    val scrollState = rememberScrollState()
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 680.dp)
                            .verticalScroll(scrollState)
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Top metadata row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.t(
                                    "Câu ${state.currentIndex + 1} / ${state.questions.size}",
                                    "Question ${state.currentIndex + 1} / ${state.questions.size}"
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                SmallTag(currentQuestion.topic.label(strings.lang), currentQuestion.topic.accentColor)
                                SmallTag(currentQuestion.difficulty.label(strings.lang), currentQuestion.difficulty.accentColor)
                            }
                        }

                        // Smoothly animated question body
                        AnimatedContent(
                            targetState = currentQuestion,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "questionTransition"
                        ) { q ->
                            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(20.dp),
                                    color = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 1.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(18.dp),
                                        verticalArrangement = Arrangement.spacedBy(14.dp)
                                    ) {
                                        Text(
                                            text = q.prompt(strings.lang),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        q.visualSpec?.let { spec ->
                                            IqVisualDiagram(visualSpec = spec)
                                        }
                                    }
                                }

                                // One-Handed Ergonomic Push-Down Spacer
                                if (settings.oneHandedMode) {
                                    Spacer(Modifier.height(36.dp))
                                }

                                // Answer options A / B / C / D
                                val options = q.options(strings.lang)
                                val revealTruth = state.instantFeedback && selectedOption != null
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    options.forEachIndexed { idx, optionText ->
                                        val isPicked = selectedOption == idx
                                        val isRight = idx == q.correctIndex
                                        val borderColor = when {
                                            revealTruth && isRight -> MaterialTheme.colorScheme.tertiary
                                            revealTruth && isPicked && !isRight -> MaterialTheme.colorScheme.error
                                            isPicked -> MaterialTheme.colorScheme.primary
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }
                                        val bgColor = when {
                                            revealTruth && isRight -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                                            revealTruth && isPicked && !isRight -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
                                            isPicked -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                        val letter = ('A' + idx).toString()

                                        Surface(
                                            shape = RoundedCornerShape(16.dp),
                                            color = bgColor,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .border(
                                                    width = if (isPicked || (revealTruth && isRight)) 2.dp else 1.dp,
                                                    color = borderColor,
                                                    shape = RoundedCornerShape(16.dp)
                                                )
                                                .clip(RoundedCornerShape(16.dp))
                                                .clickable {
                                                    viewModel.selectOption(
                                                        questionId = q.id,
                                                        optionIndex = idx,
                                                        soundEnabled = settings.soundEnabled,
                                                        vibrationEnabled = settings.vibrationEnabled
                                                    )
                                                }
                                                .testTag("option_${idx}_button")
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(34.dp)
                                                        .clip(CircleShape)
                                                        .background(
                                                            if (isPicked) MaterialTheme.colorScheme.primary
                                                            else MaterialTheme.colorScheme.surfaceContainerHigh
                                                        ),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = letter,
                                                        fontFamily = MonoFontFamily,
                                                        fontWeight = FontWeight.Bold,
                                                        color = if (isPicked) MaterialTheme.colorScheme.onPrimary
                                                        else MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                                Text(
                                                    text = optionText,
                                                    style = MaterialTheme.typography.bodyLarge,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (revealTruth && isRight) {
                                                    Icon(Icons.Filled.Check, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                                                } else if (revealTruth && isPicked && !isRight) {
                                                    Icon(Icons.Filled.Close, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                                                }
                                            }
                                        }
                                    }
                                }

                                // Instant Feedback Explanation & Optional AI Tutor in Practice Mode
                                AnimatedVisibility(visible = revealTruth) {
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainer,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(16.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp)
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Icon(
                                                    Icons.Filled.Lightbulb,
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.secondary
                                                )
                                                Text(
                                                    text = strings.explanationTitle,
                                                    style = MaterialTheme.typography.titleSmall
                                                )
                                            }
                                            Text(
                                                text = q.explanation(strings.lang),
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            FilledTonalButton(
                                                onClick = {
                                                    aiTutorViewModel.resetAiState()
                                                    showAiSheet = true
                                                },
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.testTag("practice_ai_explain_btn")
                                            ) {
                                                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                                Spacer(Modifier.width(6.dp))
                                                Text(strings.askAiTutor)
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Quick submit button in bottom area if not on last question yet all answered
                        if (state.answeredCount == state.questions.size && state.currentIndex < state.questions.lastIndex) {
                            OutlinedButton(
                                onClick = { showSubmitConfirm = true },
                                modifier = Modifier.fillMaxWidth(),
                                contentPadding = PaddingValues(vertical = 12.dp)
                            ) {
                                Icon(Icons.Filled.DoneAll, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(strings.t("Đã làm hết — Nộp bài ngay", "All Answered — Submit Now"))
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formatSeconds(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}
