package com.example.ui.screens

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.ThemeMode
import com.example.data.repository.AppSettings
import com.example.ui.i18n.AppStrings
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    settings: AppSettings,
    strings: AppStrings,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetLanguage: (AppLanguage) -> Unit,
    onSetFontScale: (Float) -> Unit,
    onSetOneHandedMode: (Boolean) -> Unit,
    onSetSoundEnabled: (Boolean) -> Unit,
    onSetVibrationEnabled: (Boolean) -> Unit,
    onSetShowTimerWarning: (Boolean) -> Unit,
    onSetNotificationsEnabled: (Boolean) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var showGuideDialog by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onSetNotificationsEnabled(true)
            scope.launch {
                snackbarHostState.showSnackbar(
                    strings.t("Đã bật nhắc nhở Thử thách IQ hằng ngày!", "Daily IQ Challenge reminder enabled!")
                )
            }
        } else {
            onSetNotificationsEnabled(false)
            scope.launch {
                snackbarHostState.showSnackbar(
                    strings.t("Quyền thông báo bị từ chối. Bạn có thể bật lại trong Cài đặt hệ thống.", "Notification permission denied. Enable it in system settings anytime.")
                )
            }
        }
    }

    if (showGuideDialog) {
        AlertDialog(
            onDismissRequest = { showGuideDialog = false },
            title = { Text(strings.guideTitle) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings.t(
                            "1. Hoạt động ngoại tuyến: Toàn bộ 200 câu hỏi 6 lĩnh vực, lời giải chi tiết, chấm điểm, biểu đồ và huy hiệu đều lưu cục bộ trên máy bằng Room Database — không cần đăng nhập.",
                            "1. Offline-First: All 200 curated questions across 6 domains, detailed explanations, grading, charts, and badges run locally via Room Database — no account required."
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = strings.t(
                            "2. Tự động lưu & Khôi phục: Mọi đáp án được lưu tức thì. Nếu ứng dụng bị đóng đột ngột, hãy bấm \"Tiếp tục làm bài\" ngay tại Trang chủ.",
                            "2. Auto-Save & Recovery: Every choice is auto-saved. If closed abruptly, tap Resume on Home to pick up seamlessly."
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = strings.t(
                            "3. Cách tính điểm IQ: Thang điểm chuẩn 70–150 dựa trên tỷ lệ đúng có trọng số độ khó (Cơ bản 1.0× đến Chuyên gia 2.2×) và điểm thưởng tốc độ khi độ chính xác ≥ 60%.",
                            "3. IQ Scoring Method: Standard 70–150 scale weighted by question difficulty (Easy 1.0× to Expert 2.2×) plus a speed efficiency bonus when accuracy ≥ 60%."
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = strings.t(
                            "4. Trợ lý AI tùy chọn: Khi xem lại đáp án hoặc luyện tập, bạn có thể bấm nút Trợ lý AI để nhận phân tích sâu trực tuyến (yêu cầu Internet).",
                            "4. Optional AI Tutor: During answer review or instant-feedback practice, tap AI Tutor for live streaming step-by-step analysis (requires Internet)."
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            confirmButton = {
                Button(onClick = { showGuideDialog = false }) {
                    Text(strings.t("Đã hiểu", "Got it"))
                }
            }
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(strings.t("Đặt lại toàn bộ dữ liệu?", "Reset all history & badges?")) },
            text = {
                Text(
                    strings.t(
                        "Thao tác này sẽ xóa toàn bộ lịch sử bài kiểm tra, biểu đồ thống kê và huy hiệu đã mở khóa. Ngân hàng câu hỏi vẫn được giữ nguyên.",
                        "This deletes all test history, analytics charts, and unlocked badges. The built-in question bank stays intact."
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                strings.t("Đã đặt lại lịch sử và thành tích.", "History and achievements reset.")
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text(strings.t("Xóa dữ liệu", "Reset"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text(strings.t("Hủy", "Cancel"))
                }
            }
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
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
                Text(strings.settingsTitle, style = MaterialTheme.typography.titleLarge)
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Appearance: Theme Mode
                item {
                    SettingsGroupCard(
                        icon = Icons.Filled.Palette,
                        title = strings.t("Giao diện Sáng / Tối", "Theme Appearance")
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(
                                ThemeMode.SYSTEM to strings.t("Hệ thống", "System"),
                                ThemeMode.LIGHT to strings.t("Sáng", "Light"),
                                ThemeMode.DARK to strings.t("Tối", "Dark")
                            ).forEach { (mode, label) ->
                                FilterChip(
                                    selected = settings.themeMode == mode,
                                    onClick = { onSetThemeMode(mode) },
                                    label = { Text(label) },
                                    modifier = Modifier.testTag("theme_${mode.key}_chip")
                                )
                            }
                        }
                    }
                }

                // Language Selector
                item {
                    SettingsGroupCard(
                        icon = Icons.Filled.Language,
                        title = strings.t("Ngôn ngữ hiển thị", "App Language")
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = settings.language == AppLanguage.VI,
                                onClick = { onSetLanguage(AppLanguage.VI) },
                                label = { Text("Tiếng Việt") },
                                modifier = Modifier.testTag("lang_vi_chip")
                            )
                            FilterChip(
                                selected = settings.language == AppLanguage.EN,
                                onClick = { onSetLanguage(AppLanguage.EN) },
                                label = { Text("English") },
                                modifier = Modifier.testTag("lang_en_chip")
                            )
                        }
                    }
                }

                // Font Size Scale with live preview
                item {
                    SettingsGroupCard(
                        icon = Icons.Filled.FormatSize,
                        title = strings.t("Kích thước chữ", "Text Size Scaling")
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                listOf(
                                    0.9f to strings.t("Nhỏ", "S"),
                                    1.0f to strings.t("Chuẩn", "M"),
                                    1.15f to strings.t("Lớn", "L"),
                                    1.3f to strings.t("Rất lớn", "XL")
                                ).forEach { (scale, label) ->
                                    FilterChip(
                                        selected = kotlin.math.abs(settings.fontScale - scale) < 0.03f,
                                        onClick = { onSetFontScale(scale) },
                                        label = { Text(label) }
                                    )
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = strings.t(
                                        "Xem trước: Nếu tất cả kỹ sư đều giỏi toán, Minh là kỹ sư...",
                                        "Preview: All engineers are skilled at math. Minh is an engineer..."
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }

                // Experience Toggles
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SettingsSwitchRow(
                                icon = Icons.Filled.PanTool,
                                title = strings.t("Chế độ dùng một tay", "One-Handed Layout"),
                                subtitle = strings.t("Hạ thấp vùng chọn đáp án thuận tầm ngón cái", "Lowers answer buttons into comfortable thumb reach"),
                                checked = settings.oneHandedMode,
                                onCheckedChange = onSetOneHandedMode
                            )
                            SettingsSwitchRow(
                                icon = Icons.Filled.VolumeUp,
                                title = strings.t("Hiệu ứng âm thanh", "Sound Effects"),
                                subtitle = strings.t("Âm thanh phản hồi nhẹ khi chọn đáp án", "Subtle audio feedback on answer selection"),
                                checked = settings.soundEnabled,
                                onCheckedChange = onSetSoundEnabled
                            )
                            SettingsSwitchRow(
                                icon = Icons.Filled.Vibration,
                                title = strings.t("Rung phản hồi", "Haptic Vibration"),
                                subtitle = strings.t("Rung nhẹ khi thao tác và nộp bài", "Tactile pulse on interactions & submission"),
                                checked = settings.vibrationEnabled,
                                onCheckedChange = onSetVibrationEnabled
                            )
                            SettingsSwitchRow(
                                icon = Icons.Filled.Timer,
                                title = strings.t("Cảnh báo 60 giây cuối", "60-Second Timer Alert"),
                                subtitle = strings.t("Đổi màu bộ đếm khi sắp hết thời gian", "Highlights countdown during the final minute"),
                                checked = settings.showTimerWarning,
                                onCheckedChange = onSetShowTimerWarning
                            )
                            SettingsSwitchRow(
                                icon = Icons.Filled.Notifications,
                                title = strings.t("Nhắc nhở Thử thách hằng ngày", "Daily Challenge Reminder"),
                                subtitle = strings.t(
                                    "Nhắc luyện trí não lúc %02d:%02d mỗi ngày".format(settings.reminderHour, settings.reminderMinute),
                                    "Daily cognitive prompt at %02d:%02d".format(settings.reminderHour, settings.reminderMinute)
                                ),
                                checked = settings.notificationsEnabled,
                                onCheckedChange = { wantEnable ->
                                    if (wantEnable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        onSetNotificationsEnabled(wantEnable)
                                    }
                                }
                            )
                        }
                    }
                }

                // User Guide & Reset Data
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { showGuideDialog = true }
                                .testTag("user_guide_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(Icons.Filled.HelpOutline, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(strings.guideTitle, style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        strings.t("Chi tiết thang điểm IQ & hướng dẫn sử dụng ngoại tuyến", "IQ scoring scale & offline usage guide"),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { showResetConfirm = true }
                                .testTag("reset_progress_btn")
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(Icons.Filled.DeleteForever, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        strings.t("Đặt lại lịch sử & thành tích", "Reset History & Achievements"),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                    Text(
                                        strings.t("Xóa tiến độ cục bộ trên thiết bị này", "Clear local progress stored on this device"),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun SettingsGroupCard(
    icon: ImageVector,
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                Text(title, style = MaterialTheme.typography.titleSmall)
            }
            content()
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
