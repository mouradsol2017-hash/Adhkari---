package com.example.ui.screens

import android.view.SoundEffectConstants
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.KeepScreenOnEffect
import com.example.data.model.AppLanguage
import com.example.localization.AppStrings
import com.example.ui.components.IslamicGeometricBackground
import com.example.ui.components.TasbihProgressRing
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.viewmodel.AzkariUiState

@Composable
fun TasbihScreen(
    uiState: AzkariUiState,
    strings: AppStrings,
    onTapTasbih: () -> Boolean,
    onResetCurrent: () -> Unit,
    onSelectPhrase: (String, Int) -> Unit,
    onAddCustomPhrase: (String, String, Int) -> Unit,
    onDeleteCustomPhrase: (String) -> Unit,
    onSelectTarget: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    KeepScreenOnEffect(enabled = uiState.settings.keepScreenOn)

    val haptic = LocalHapticFeedback.current
    val view = LocalView.current
    var showPhraseDialog by remember { mutableStateOf(false) }
    var showAddPhraseDialog by remember { mutableStateOf(false) }
    var showCustomTargetDialog by remember { mutableStateOf(false) }

    val selectedPhrase = remember(uiState.settings.tasbihPhraseId, uiState.allTasbihPhrases) {
        uiState.allTasbihPhrases.firstOrNull {
            it.id == uiState.settings.tasbihPhraseId
        } ?: uiState.allTasbihPhrases.first()
    }

    val currentCount = uiState.settings.tasbihCurrentCount
    val target = uiState.settings.tasbihTarget
    val isOpenMode = target <= 0L || target >= 9999L
    val rawProgress = if (isOpenMode) {
        if (currentCount == 0L) 0f
        else {
            val mod = (currentCount % 33L)
            if (mod == 0L) 1f else mod / 33f
        }
    } else {
        (currentCount.toFloat() / target.toFloat()).coerceIn(0f, 1f)
    }
    val animatedProgress by animateFloatAsState(
        targetValue = rawProgress,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = 300f),
        label = "tasbih_ring_progress"
    )

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        // Compact Top Control Bar (Phrase Selector, Target Chips including Open Mode, Reset)
        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
            tonalElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledTonalButton(
                        onClick = { showPhraseDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .testTag("tasbih_phrase_selector")
                    ) {
                        Text(
                            text = selectedPhrase.arabic,
                            fontFamily = AmiriFontFamily,
                            maxLines = 1
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = strings.selectPhrase
                        )
                    }

                    IconButton(
                        onClick = onResetCurrent,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("tasbih_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = strings.reset
                        )
                    }
                }

                val presetTargets = listOf(0L, 33L, 99L, 100L, 1000L)
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    item {
                        FilterChip(
                            selected = isOpenMode,
                            onClick = { onSelectTarget(0L) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.AllInclusive,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(strings.openTarget) },
                            modifier = Modifier.testTag("tasbih_target_open")
                        )
                    }
                    items(presetTargets.drop(1)) { value ->
                        FilterChip(
                            selected = !isOpenMode && target == value,
                            onClick = { onSelectTarget(value) },
                            label = { Text(value.toString()) },
                            modifier = Modifier.testTag("tasbih_target_$value")
                        )
                    }
                    item {
                        val isCustomTarget = !isOpenMode && target !in presetTargets
                        FilterChip(
                            selected = isCustomTarget,
                            onClick = { showCustomTargetDialog = true },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Tune,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = {
                                Text(if (isCustomTarget) target.toString() else strings.customTargetLabel)
                            },
                            modifier = Modifier.testTag("tasbih_target_custom")
                        )
                    }
                }
            }
        }

        // Full-Screen Tap-Anywhere Eyes-Free Tasbih Area
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(
                        bounded = true,
                        color = MaterialTheme.colorScheme.secondary
                    ),
                    onClick = {
                        val completedCycle = onTapTasbih()
                        if (uiState.settings.soundEnabled) {
                            view.playSoundEffect(SoundEffectConstants.CLICK)
                        }
                        if (uiState.settings.hapticEnabled) {
                            haptic.performHapticFeedback(
                                if (completedCycle) HapticFeedbackType.LongPress
                                else HapticFeedbackType.TextHandleMove
                            )
                        }
                    }
                )
                .testTag("tasbih_tap_surface"),
            contentAlignment = Alignment.Center
        ) {
            IslamicGeometricBackground(modifier = Modifier.fillMaxSize())

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = selectedPhrase.arabic,
                    fontFamily = AmiriFontFamily,
                    fontSize = 28.sp,
                    lineHeight = 44.sp,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )

                val subText = when (uiState.language) {
                    AppLanguage.AR -> selectedPhrase.translationEn.takeIf { selectedPhrase.isCustom } ?: ""
                    AppLanguage.EN -> listOf(selectedPhrase.transliteration, selectedPhrase.translationEn)
                        .filter { it.isNotBlank() }
                        .joinToString("\n")
                    AppLanguage.FR -> listOf(selectedPhrase.transliteration, selectedPhrase.translationFr)
                        .filter { it.isNotBlank() }
                        .joinToString("\n")
                }
                if (subText.isNotBlank()) {
                    Text(
                        text = subText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                // Glowing Circular Progress Ring & Count
                Box(
                    modifier = Modifier.size(236.dp),
                    contentAlignment = Alignment.Center
                ) {
                    TasbihProgressRing(
                        progress = animatedProgress,
                        modifier = Modifier.fillMaxSize()
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = currentCount.toString(),
                            style = MaterialTheme.typography.displayLarge.copy(fontSize = 60.sp),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.testTag("tasbih_count_text")
                        )
                        Text(
                            text = if (isOpenMode) "∞" else "/ $target",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                // Round / Open Badge + Lifetime Counter Pills
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isOpenMode) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f),
                            tonalElevation = 1.dp
                        ) {
                            Text(
                                text = strings.openModeBadge,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                                    .testTag("tasbih_open_badge")
                            )
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.85f),
                            tonalElevation = 1.dp
                        ) {
                            Text(
                                text = "${strings.roundLabel}: ${uiState.settings.tasbihRoundCount}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                                    .testTag("tasbih_round_text")
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                        tonalElevation = 2.dp
                    ) {
                        Text(
                            text = "${strings.lifetimeLabel}: ${uiState.settings.tasbihTotalLifetime}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TouchApp,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.tapAnywhereHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    if (showPhraseDialog) {
        var phraseSearch by remember { mutableStateOf("") }
        val filteredPhrases = remember(phraseSearch, uiState.allTasbihPhrases) {
            val q = phraseSearch.trim()
            if (q.isEmpty()) uiState.allTasbihPhrases
            else uiState.allTasbihPhrases.filter { p ->
                p.arabic.contains(q, ignoreCase = true) ||
                    p.transliteration.contains(q, ignoreCase = true) ||
                    p.translationEn.contains(q, ignoreCase = true) ||
                    p.translationFr.contains(q, ignoreCase = true)
            }
        }

        AlertDialog(
            onDismissRequest = { showPhraseDialog = false },
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(strings.selectPhrase, modifier = Modifier.weight(1f))
                    IconButton(
                        onClick = {
                            showPhraseDialog = false
                            showAddPhraseDialog = true
                        },
                        modifier = Modifier.testTag("add_custom_tasbih_phrase_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = strings.addCustomPhrase
                        )
                    }
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = phraseSearch,
                        onValueChange = { phraseSearch = it },
                        placeholder = { Text(strings.searchPhraseHint) },
                        leadingIcon = {
                            Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 360.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filteredPhrases, key = { it.id }) { phrase ->
                            val isSelected = phrase.id == selectedPhrase.id
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        onSelectPhrase(phrase.id, phrase.defaultTarget)
                                        showPhraseDialog = false
                                    },
                                color = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = phrase.arabic,
                                            fontFamily = AmiriFontFamily,
                                            style = MaterialTheme.typography.titleLarge,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val targetDesc = if (phrase.defaultTarget <= 0) {
                                            strings.openTarget
                                        } else {
                                            "${strings.targetLabel}: ${phrase.defaultTarget}"
                                        }
                                        val subtitle = when (uiState.language) {
                                            AppLanguage.AR -> phrase.translationEn.ifBlank { targetDesc }
                                            AppLanguage.EN -> phrase.translationEn.ifBlank { targetDesc }
                                            AppLanguage.FR -> phrase.translationFr.ifBlank { targetDesc }
                                        }
                                        Text(
                                            text = subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (phrase.isCustom) {
                                        IconButton(
                                            onClick = { onDeleteCustomPhrase(phrase.id) }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.DeleteOutline,
                                                contentDescription = strings.delete,
                                                tint = MaterialTheme.colorScheme.error
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPhraseDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }

    if (showAddPhraseDialog) {
        AddCustomTasbihPhraseDialog(
            strings = strings,
            onDismiss = { showAddPhraseDialog = false },
            onSave = { arabic, note, targetCount ->
                onAddCustomPhrase(arabic, note, targetCount)
                showAddPhraseDialog = false
            }
        )
    }

    if (showCustomTargetDialog) {
        var customTargetStr by remember {
            mutableStateOf(if (isOpenMode) "33" else target.toString())
        }
        AlertDialog(
            onDismissRequest = { showCustomTargetDialog = false },
            title = { Text(strings.customTargetLabel) },
            text = {
                OutlinedTextField(
                    value = customTargetStr,
                    onValueChange = { input -> customTargetStr = input.filter { it.isDigit() }.take(5) },
                    label = { Text(strings.targetCountLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val valLong = customTargetStr.toLongOrNull()?.coerceIn(1L, 99999L) ?: 33L
                        onSelectTarget(valLong)
                        showCustomTargetDialog = false
                    }
                ) {
                    Text(strings.save)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCustomTargetDialog = false }) {
                    Text(strings.cancel)
                }
            }
        )
    }
}

@Composable
private fun AddCustomTasbihPhraseDialog(
    strings: AppStrings,
    onDismiss: () -> Unit,
    onSave: (String, String, Int) -> Unit
) {
    var arabic by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var isOpen by remember { mutableStateOf(false) }
    var targetStr by remember { mutableStateOf("33") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.addCustomPhrase) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = arabic,
                    onValueChange = { if (it.length <= 240) arabic = it },
                    label = { Text(strings.customPhraseArabicLabel) },
                    singleLine = false,
                    maxLines = 3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_tasbih_arabic_input")
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { if (it.length <= 240) note = it },
                    label = { Text(strings.customPhraseNoteLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = strings.openTargetSwitchLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Switch(
                        checked = isOpen,
                        onCheckedChange = { isOpen = it }
                    )
                }
                if (!isOpen) {
                    OutlinedTextField(
                        value = targetStr,
                        onValueChange = { input -> targetStr = input.filter { it.isDigit() }.take(5) },
                        label = { Text(strings.targetCountLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val count = if (isOpen) 0 else (targetStr.toIntOrNull()?.coerceIn(1, 99999) ?: 33)
                    onSave(arabic, note, count)
                },
                enabled = arabic.isNotBlank(),
                modifier = Modifier.testTag("save_custom_tasbih_button")
            ) {
                Text(strings.save)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.cancel)
            }
        }
    )
}
