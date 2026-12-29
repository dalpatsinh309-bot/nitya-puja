package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.HindiReminderType
import com.example.model.HindiTithiReminder
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.util.PanchangCalculator
import com.example.util.PanchangInfo
import com.example.util.SadhanaAndReminderUtils
import java.util.Calendar
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SadhanaTrackerAndRemindersScreen(
    profile: UserProfile,
    panchangOverrides: Map<String, String>,
    completedPujaDates: Set<String>,
    hindiTithiReminders: List<HindiTithiReminder>,
    onTogglePujaDate: (String) -> Unit,
    onAddReminder: (HindiTithiReminder) -> Unit,
    onRemoveReminder: (String) -> Unit,
    initialTab: Int = 0,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    val todayPanchang = remember(profile.state, profile.city, panchangOverrides) {
        PanchangCalculator.getTodayPanchang(
            overrides = panchangOverrides,
            profile = profile
        )
    }

    var showAddDialog by remember { mutableStateOf(false) }

    if (showAddDialog) {
        AddHindiTithiReminderDialog(
            defaultPanchang = todayPanchang,
            onDismiss = { showAddDialog = false },
            onSave = { reminder ->
                onAddReminder(reminder)
                showAddDialog = false
            }
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                    Text(
                        text = "साधना कैलेंडर व तिथि रिमाइंडर",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "आज की IST तिथि: ${todayPanchang.lunarMonth} · ${todayPanchang.paksha} · ${todayPanchang.tithi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            PrimaryTabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = {
                        Text(
                            text = "साधना कैलेंडर",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    icon = { Icon(Icons.Filled.CalendarMonth, contentDescription = null) },
                    modifier = Modifier.testTag("tracker_tab_calendar")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = {
                        Text(
                            text = "तिथि रिमाइंडर (${hindiTithiReminders.size.toDevanagariDigits()})",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    icon = { Icon(Icons.Filled.NotificationsActive, contentDescription = null) },
                    modifier = Modifier.testTag("tracker_tab_reminders")
                )
            }

            if (selectedTab == 0) {
                SadhanaMonthlyCalendarContent(
                    completedPujaDates = completedPujaDates,
                    onTogglePujaDate = onTogglePujaDate
                )
            } else {
                HindiTithiRemindersContent(
                    reminders = hindiTithiReminders,
                    todayPanchang = todayPanchang,
                    onOpenAddDialog = { showAddDialog = true },
                    onRemoveReminder = onRemoveReminder
                )
            }
        }
    }
}

@Composable
private fun SadhanaMonthlyCalendarContent(
    completedPujaDates: Set<String>,
    onTogglePujaDate: (String) -> Unit
) {
    val todayCal = remember { SadhanaAndReminderUtils.istCalendar() }
    val todayKey = remember { SadhanaAndReminderUtils.todayIstKey() }
    var displayedYear by remember { mutableIntStateOf(todayCal.get(Calendar.YEAR)) }
    var displayedMonth by remember { mutableIntStateOf(todayCal.get(Calendar.MONTH)) }

    val monthCount = remember(completedPujaDates, displayedYear, displayedMonth) {
        SadhanaAndReminderUtils.countCompletedInMonth(completedPujaDates, displayedYear, displayedMonth)
    }
    val currentStreak = remember(completedPujaDates, todayKey) {
        SadhanaAndReminderUtils.calculateCurrentStreak(completedPujaDates, todayKey)
    }
    val isTodayMarked = todayKey in completedPujaDates

    val firstDayOfMonthCal = remember(displayedYear, displayedMonth) {
        SadhanaAndReminderUtils.istCalendar().apply {
            set(Calendar.YEAR, displayedYear)
            set(Calendar.MONTH, displayedMonth)
            set(Calendar.DAY_OF_MONTH, 1)
        }
    }
    val daysInMonth = firstDayOfMonthCal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val startWeekdayOffset = firstDayOfMonthCal.get(Calendar.DAY_OF_WEEK) - Calendar.SUNDAY

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Monthly Stats Strip
        item(key = "calendar_stats") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "🪔 इस माह साधना",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "${monthCount.toDevanagariDigits()} दिन",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "🔥 नियमित श्रृंखला",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "${currentStreak.toDevanagariDigits()} दिन",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        // Quick mark today CTA
        item(key = "mark_today_cta") {
            Button(
                onClick = { onTogglePujaDate(todayKey) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("tracker_toggle_today_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isTodayMarked) {
                        "🪔 आज की पूजा पूर्ण अंकित है (हटाने हेतु टैप करें)"
                    } else {
                        "आज की पूजा पूर्ण हुई — तिलक / दीपक लगाएं"
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Monthly Calendar Card
        item(key = "calendar_grid_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Month navigation header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                if (displayedMonth == 0) {
                                    displayedMonth = 11
                                    displayedYear--
                                } else {
                                    displayedMonth--
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("calendar_prev_month")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                contentDescription = "पिछला माह"
                            )
                        }
                        Text(
                            text = "${SadhanaAndReminderUtils.hindiMonthName(displayedMonth)} ${displayedYear.toDevanagariDigits()}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        IconButton(
                            onClick = {
                                if (displayedMonth == 11) {
                                    displayedMonth = 0
                                    displayedYear++
                                } else {
                                    displayedMonth++
                                }
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("calendar_next_month")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "अगला माह"
                            )
                        }
                    }

                    // Weekday headers
                    val weekdays = listOf("रवि", "सोम", "मंगल", "बुध", "गुरु", "शुक्र", "शनि")
                    Row(modifier = Modifier.fillMaxWidth()) {
                        weekdays.forEach { wd ->
                            Text(
                                text = wd,
                                modifier = Modifier.weight(1f),
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // Calendar cells in rows of 7
                    val totalCells = startWeekdayOffset + daysInMonth
                    val numRows = (totalCells + 6) / 7
                    for (row in 0 until numRows) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            for (col in 0 until 7) {
                                val cellIndex = row * 7 + col
                                val dayNum = cellIndex - startWeekdayOffset + 1
                                if (dayNum in 1..daysInMonth) {
                                    val dateKey = SadhanaAndReminderUtils.formatDateKey(
                                        displayedYear,
                                        displayedMonth,
                                        dayNum
                                    )
                                    val isCompleted = dateKey in completedPujaDates
                                    val isToday = dateKey == todayKey
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(0.95f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                when {
                                                    isCompleted -> MaterialTheme.colorScheme.primaryContainer
                                                    isToday -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                                                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
                                                }
                                            )
                                            .border(
                                                width = if (isToday) 2.dp else 0.5.dp,
                                                color = if (isToday) {
                                                    MaterialTheme.colorScheme.primary
                                                } else {
                                                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                                },
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .clickable { onTogglePujaDate(dateKey) }
                                            .testTag("calendar_day_$dateKey"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = dayNum.toDevanagariDigits(),
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = if (isToday || isCompleted) FontWeight.Bold else FontWeight.Normal,
                                                color = if (isCompleted) {
                                                    MaterialTheme.colorScheme.onPrimaryContainer
                                                } else {
                                                    MaterialTheme.colorScheme.onSurface
                                                }
                                            )
                                            if (isCompleted) {
                                                Text(
                                                    text = "🪔",
                                                    fontSize = 13.sp,
                                                    lineHeight = 14.sp
                                                )
                                            } else {
                                                Spacer(modifier = Modifier.height(14.dp))
                                            }
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }

                    Text(
                        text = "किसी भी तारीख पर टैप करके पूजा पूर्ण होने का तिलक/दीपक निशान लगाएं या हटाएं। जब आप पूजा का कोई चरण पूर्ण करते हैं, तो आज का दिन स्वतः जुड़ जाता है।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun HindiTithiRemindersContent(
    reminders: List<HindiTithiReminder>,
    todayPanchang: PanchangInfo,
    onOpenAddDialog: () -> Unit,
    onRemoveReminder: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "add_reminder_header") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "पारिवारिक हिंदी तिथि स्मरण",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "अपने परिवार के जन्मदिन, पूर्वजों की श्राद्ध तिथि या पुण्यतिथि (मास, पक्ष व तिथि) सहेजें। जिस दिन आज का IST पंचांग मेल खाएगा, होम स्क्रीन पर स्वतः रिमाइंडर दिखेगा।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 19.sp
                    )
                    Button(
                        onClick = onOpenAddDialog,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("add_tithi_reminder_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("नई हिंदी तिथि जोड़ें")
                    }
                }
            }
        }

        if (reminders.isEmpty()) {
            item(key = "reminders_empty") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EventNote,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        )
                        Text(
                            text = "अभी कोई तिथि सहेजी नहीं गई है",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "ऊपर 'नई हिंदी तिथि जोड़ें' बटन दबाकर जन्मदिन या श्राद्ध तिथि सुरक्षित करें।",
                            style = MaterialTheme.typography.bodySmall,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        } else {
            items(reminders, key = { it.id }) { reminder ->
                val matchesToday = SadhanaAndReminderUtils.matchesTodayPanchang(reminder, todayPanchang)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tithi_reminder_card_${reminder.id}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (matchesToday) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    ),
                    border = BorderStroke(
                        width = if (matchesToday) 1.5.dp else 1.dp,
                        color = if (matchesToday) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant
                        }
                    )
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
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(
                                    if (matchesToday) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.secondaryContainer
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when (reminder.type) {
                                    HindiReminderType.BIRTHDAY -> Icons.Filled.Cake
                                    HindiReminderType.SHRADDHA,
                                    HindiReminderType.PUNYATITHI -> Icons.Filled.Spa
                                    HindiReminderType.OTHER -> Icons.Filled.NotificationsActive
                                },
                                contentDescription = reminder.type.labelHindi,
                                tint = if (matchesToday) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            if (matchesToday) {
                                Text(
                                    text = "🔔 आज यही पावन तिथि है!",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(
                                text = reminder.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${reminder.type.labelHindi} · ${reminder.lunarMonth} ${reminder.paksha} · ${reminder.tithi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (reminder.note.isNotBlank()) {
                                Text(
                                    text = reminder.note,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        IconButton(
                            onClick = { onRemoveReminder(reminder.id) },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("delete_tithi_reminder_${reminder.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = "रिमाइंडर हटाएं",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddHindiTithiReminderDialog(
    defaultPanchang: PanchangInfo,
    onDismiss: () -> Unit,
    onSave: (HindiTithiReminder) -> Unit
) {
    val months = PanchangCalculator.lunarMonthOptions
    val pakshas = PanchangCalculator.pakshaOptions

    var name by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(HindiReminderType.BIRTHDAY) }
    var selectedMonth by remember {
        val normalized = SadhanaAndReminderUtils.normalizeLunarMonth(defaultPanchang.lunarMonth)
        mutableStateOf(months.firstOrNull { it.startsWith(normalized) } ?: months.first())
    }
    var selectedPaksha by remember {
        val normalized = SadhanaAndReminderUtils.normalizePaksha(defaultPanchang.paksha)
        mutableStateOf(pakshas.firstOrNull { it == normalized } ?: pakshas.first())
    }
    val tithiOptions = remember(selectedPaksha) {
        PanchangCalculator.tithiOptionsForPaksha(selectedPaksha)
    }
    var selectedTithi by remember(selectedPaksha) {
        val normalized = SadhanaAndReminderUtils.normalizeTithi(defaultPanchang.tithi)
        mutableStateOf(
            tithiOptions.firstOrNull {
                SadhanaAndReminderUtils.normalizeTithi(it) == normalized
            } ?: tithiOptions.first()
        )
    }

    var monthExpanded by remember { mutableStateOf(false) }
    var pakshaExpanded by remember { mutableStateOf(false) }
    var tithiExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "नई हिंदी तिथि जोड़ें",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("व्यक्ति का नाम *") },
                    placeholder = { Text("उदा. दादा जी, पुत्र का नाम") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("reminder_name_input")
                )

                Text(
                    text = "तिथि का प्रकार:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(HindiReminderType.BIRTHDAY, HindiReminderType.SHRADDHA).forEach { type ->
                            FilterChip(
                                selected = selectedType == type,
                                onClick = { selectedType = type },
                                label = { Text(type.labelHindi, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(HindiReminderType.PUNYATITHI, HindiReminderType.OTHER).forEach { type ->
                            FilterChip(
                                selected = selectedType == type,
                                onClick = { selectedType = type },
                                label = { Text(type.labelHindi, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            )
                        }
                    }
                }

                // Month Dropdown
                ExposedDropdownMenuBox(
                    expanded = monthExpanded,
                    onExpandedChange = { monthExpanded = !monthExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedMonth,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("हिंदी मास") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = monthExpanded) },
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = monthExpanded,
                        onDismissRequest = { monthExpanded = false }
                    ) {
                        months.forEach { month ->
                            DropdownMenuItem(
                                text = { Text(month) },
                                onClick = {
                                    selectedMonth = month
                                    monthExpanded = false
                                }
                            )
                        }
                    }
                }

                // Paksha Dropdown
                ExposedDropdownMenuBox(
                    expanded = pakshaExpanded,
                    onExpandedChange = { pakshaExpanded = !pakshaExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedPaksha,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("पक्ष") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = pakshaExpanded) },
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = pakshaExpanded,
                        onDismissRequest = { pakshaExpanded = false }
                    ) {
                        pakshas.forEach { paksha ->
                            DropdownMenuItem(
                                text = { Text(paksha) },
                                onClick = {
                                    selectedPaksha = paksha
                                    pakshaExpanded = false
                                }
                            )
                        }
                    }
                }

                // Tithi Dropdown
                ExposedDropdownMenuBox(
                    expanded = tithiExpanded,
                    onExpandedChange = { tithiExpanded = !tithiExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedTithi,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("तिथि") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = tithiExpanded) },
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = tithiExpanded,
                        onDismissRequest = { tithiExpanded = false }
                    ) {
                        tithiOptions.forEach { tithi ->
                            DropdownMenuItem(
                                text = { Text(tithi) },
                                onClick = {
                                    selectedTithi = tithi
                                    tithiExpanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("टिप्पणी / स्मरण (वैकल्पिक)") },
                    placeholder = { Text("उदा. तर्पण / दीपदान / प्रसाद") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val trimmed = name.trim()
                    if (trimmed.isNotEmpty()) {
                        onSave(
                            HindiTithiReminder(
                                id = UUID.randomUUID().toString(),
                                name = trimmed,
                                type = selectedType,
                                lunarMonth = selectedMonth,
                                paksha = selectedPaksha,
                                tithi = selectedTithi,
                                note = note.trim()
                            )
                        )
                    }
                },
                enabled = name.trim().isNotEmpty(),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("save_tithi_reminder_button")
            ) {
                Text("सहेजें")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text("रद्द करें")
            }
        }
    )
}
