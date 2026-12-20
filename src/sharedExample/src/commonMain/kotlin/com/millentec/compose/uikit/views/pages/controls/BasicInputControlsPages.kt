package com.millentec.compose.uikit.views.pages.controls

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.component.input.*
import com.millentec.compose.uikit.component.layout.UIKitSettingsExpander
import com.millentec.compose.uikit.foundation.ControlGalleryBasic
import com.millentec.compose.uikit.foundation.Pages
import com.millentec.compose.uikit.foundation.helper.toHsv
import com.millentec.compose.uikit.foundation.layout.UIKitCardScope
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.*
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitComponentsTheme
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitRoundedCornerShape
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.views.component.CommonSlider

val BasicInputControls = listOf(
    object: ControlGalleryBasic(Pages.Controls_BasicInputs_Button) {
        private val buttonSize = mutableStateOf(IntSize.Zero)
        private val buttonEnabled = mutableStateOf(true)
        private val buttonBackground = mutableStateOf<Color?>(null)
        private val buttonCornerRadius = mutableStateOf(1f)

        override fun LazyListScope.description() {
            item {
                Text(
                    text = LocalStrings.current.controls.inputs.button.description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )
            }
        }

        @Composable
        override fun ControlView() {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = LocalStrings.current.controls.inputs.button.button0Description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )

                Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val uikitColors = UIKitColors
                    val count = remember { mutableStateOf(0) }

                    UIKitButton(
                        modifier = Modifier
                            .onSizeChanged {
                                buttonSize.value = it
                            },
                        text = LocalStrings.current.controls.inputs.button.button0Content,
                        shape = UIKitRoundedCornerShape(
                            (buttonSize.value.height / LocalDensity.current.density / 2).dp * buttonCornerRadius.value
                        ),
                        enabled = buttonEnabled.value,
                        colors = UIKitButtonColors.default(
                            surface = buttonBackground.value ?: UIKitComponentsTheme.buttonControl.surface
                        ),
                        onClick = {
                            count.value++
                        }
                    )

                    Spacer(Modifier.width(UIKitSpacing.basicSpacing))

                    Text(
                        text = LocalStrings.current.controls.inputs.button.buttonHint(count.value),
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )
                }

                Spacer(Modifier.height(UIKitSpacing.basicSpacing))

                Text(
                    text = LocalStrings.current.controls.inputs.button.button1Description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )

                Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val count = remember { mutableStateOf(0) }
                    val buttonSize = remember { mutableStateOf(IntSize.Zero) }

                    UIKitButton(
                        modifier = Modifier
                            .onSizeChanged {
                                buttonSize.value = it
                            },
                        text = LocalStrings.current.controls.inputs.button.button1Content,
                        shape = UIKitRoundedCornerShape(
                            (buttonSize.value.height / LocalDensity.current.density / 2).dp * buttonCornerRadius.value
                        ),
                        enabled = buttonEnabled.value,
                        colors = UIKitButtonColors.default(
                            surface = buttonBackground.value ?: UIKitComponentsTheme.buttonControl.surface
                        ),
                        icon = FluentIcons.Add,
                        onClick = {
                            count.value++
                        }
                    )

                    Spacer(Modifier.width(UIKitSpacing.basicSpacing))

                    Text(
                        text = LocalStrings.current.controls.inputs.button.buttonHint(count.value),
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )
                }
            }
        }

        @Composable
        override fun UIKitCardScope.ControlOption() {
            SettingCard(
                title = LocalStrings.current.controls.inputs.common.enabled,
                icon = FluentIcons.checkmarkCircle(UIKitColors.text.primary, true),
                onClick = {
                    buttonEnabled.value = !buttonEnabled.value
                }
            ) {
                UIKitToggleSwitch(
                    checked = buttonEnabled.value,
                    onCheckedChange = {
                        buttonEnabled.value = it
                    }
                )
            }
            Divider()
            Item {
                CommonSlider(
                    state = buttonCornerRadius,
                    iconStart = {
                        Icon(
                            modifier = Modifier.size(UIKitTypography.body.lineHeight.value.dp),
                            imageVector = FluentIcons.Square,
                            contentDescription = LocalStrings.current.controls.inputs.common.rectangle,
                            tint = UIKitColors.text.primary
                        )
                    },
                    iconEnd = {
                        Icon(
                            modifier = Modifier.size(UIKitTypography.body.lineHeight.value.dp),
                            imageVector = FluentIcons.Circle,
                            contentDescription = LocalStrings.current.controls.inputs.common.rounded,
                            tint = UIKitColors.text.primary
                        )
                    }
                )
            }
            Divider()
            Item {
                val backgroundPickerExpanded = remember { mutableStateOf(false) }
                UIKitSettingsExpander(
                    expanded = backgroundPickerExpanded.value,
                    onClick = {
                        backgroundPickerExpanded.value = !backgroundPickerExpanded.value
                    },
                    title = LocalStrings.current.controls.inputs.common.color,
                    icon = FluentIcons.Color,
                    cornerRadius = 0.dp
                ) {
                    val uikitComponentColors = UIKitComponentsTheme
                    val color = remember { mutableStateOf((buttonBackground.value ?: uikitComponentColors.buttonControl.surface).toHsv()) }
                    LaunchedEffect(color.value) {
                        buttonBackground.value = color.value.getColor()
                    }

                    UIKitHSVColorPicker(
                        color = color.value,
                        onColorChange = {
                            color.value = it
                        }
                    )
                }
            }
        }

        @Composable
        override fun exampleCode(): String {
            return """
                val count = remember { mutableStateOf(0) }
                UIKitButton(
                    text = "Add",
                    icon = FluentIcons.Add,
                    enabled = ${buttonEnabled.value},
                    shape = RoundedCornerShape(${buttonCornerRadius.value * buttonSize.value.height / LocalDensity.current.density / 2}.dp),
                    colors = UIKitButtonColors.default(
                        background = Color(0x${(buttonBackground.value ?: UIKitComponentsTheme.buttonControl.surface).toArgb().toHexString(HexFormat.UpperCase)})
                    ),
                    onClick = {
                        count.value++
                    }
                )
            """.trimIndent()
        }
    },
    object: ControlGalleryBasic(Pages.Controls_BasicInputs_ToggleButton) {
        private val buttonSize = mutableStateOf(IntSize.Zero)
        private val buttonEnabled = mutableStateOf(true)
        private val buttonBackground = mutableStateOf<Color?>(null)
        private val buttonCornerRadius = mutableStateOf(1f)

        override fun LazyListScope.description() {
            item {
                Text(
                    text = LocalStrings.current.controls.inputs.toggleButton.description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )
            }
        }

        @Composable
        override fun ControlView() {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = LocalStrings.current.controls.inputs.toggleButton.button0Description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )

                Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val uikitColors = UIKitColors
                    val checked = remember { mutableStateOf(false) }

                    UIKitToggleButton(
                        modifier = Modifier
                            .onSizeChanged {
                                buttonSize.value = it
                            },
                        checked = checked.value,
                        text = LocalStrings.current.controls.inputs.toggleButton.button0Content,
                        shape = UIKitRoundedCornerShape(
                            (buttonSize.value.height / LocalDensity.current.density / 2).dp * buttonCornerRadius.value
                        ),
                        enabled = buttonEnabled.value,
                        colors = UIKitToggleButtonColors.default(
                            surfaceChecked = buttonBackground.value ?: UIKitSystemColors.controlAccentColor
                        ),
                        onCheckedChange = {
                            checked.value = it
                        }
                    )

                    Spacer(Modifier.width(UIKitSpacing.itemSpacing))

                    Text(
                        text = if (checked.value)
                            LocalStrings.current.controls.inputs.toggleButton.buttonHintChecked
                        else LocalStrings.current.controls.inputs.toggleButton.buttonHintUnchecked,
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )
                }

                Spacer(Modifier.height(UIKitSpacing.itemSpacing))

                Text(
                    text = LocalStrings.current.controls.inputs.toggleButton.button1Description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )

                Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val checked = remember { mutableStateOf(false) }
                    val buttonSize = remember { mutableStateOf(IntSize.Zero) }

                    UIKitToggleButton(
                        modifier = Modifier
                            .onSizeChanged {
                                buttonSize.value = it
                            },
                        text = LocalStrings.current.controls.inputs.toggleButton.button1Content,
                        checked = checked.value,
                        shape = UIKitRoundedCornerShape(
                            (buttonSize.value.height / LocalDensity.current.density / 2).dp * buttonCornerRadius.value
                        ),
                        enabled = buttonEnabled.value,
                        colors = UIKitToggleButtonColors.default(
                            surfaceChecked = buttonBackground.value ?: UIKitSystemColors.controlAccentColor
                        ),
                        icon = FluentIcons.Checkmark,
                        onCheckedChange = {
                            checked.value = it
                        }
                    )

                    Spacer(Modifier.width(UIKitSpacing.itemSpacing))

                    Text(
                        text = if (checked.value)
                            LocalStrings.current.controls.inputs.toggleButton.buttonHintChecked
                        else LocalStrings.current.controls.inputs.toggleButton.buttonHintUnchecked,
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )
                }
            }
        }

        @Composable
        override fun exampleCode(): String {
            return """
                val checked = remember { mutableStateOf(false) }
                UIKitToggleButton(
                    enabled = ${buttonEnabled.value},
                    checked = checked.value,
                    text = "Button",
                    shape = RoundedCornerShape(${buttonCornerRadius.value * buttonSize.value.height / LocalDensity.current.density / 2}.dp),
                    colors = UIKitToggleButtonColors.default(
                        backgroundChecked = Color(0x${(buttonBackground.value ?: UIKitComponentsTheme.buttonControl.surface).toArgb().toHexString(HexFormat.UpperCase)})
                    ),
                    onCheckedChange = {
                        checked.value = it
                    }
                )
            """.trimIndent()
        }

        @Composable
        override fun UIKitCardScope.ControlOption() {
            SettingCard(
                title = LocalStrings.current.controls.inputs.common.enabled,
                icon = FluentIcons.checkmarkCircle(UIKitColors.text.primary, true),
                onClick = {
                    buttonEnabled.value = !buttonEnabled.value
                }
            ) {
                UIKitToggleSwitch(
                    checked = buttonEnabled.value,
                    onCheckedChange = {
                        buttonEnabled.value = it
                    }
                )
            }
            Divider()
            Item {
                CommonSlider(
                    state = buttonCornerRadius,
                    iconStart = {
                        Icon(
                            modifier = Modifier.size(UIKitTypography.body.lineHeight.value.dp),
                            imageVector = FluentIcons.Square,
                            contentDescription = LocalStrings.current.controls.inputs.common.rectangle,
                            tint = UIKitColors.text.primary
                        )
                    },
                    iconEnd = {
                        Icon(
                            modifier = Modifier.size(UIKitTypography.body.lineHeight.value.dp),
                            imageVector = FluentIcons.Circle,
                            contentDescription = LocalStrings.current.controls.inputs.common.rounded,
                            tint = UIKitColors.text.primary
                        )
                    }
                )
            }
            Divider()
            Item {
                val backgroundPickerExpanded = remember { mutableStateOf(false) }
                UIKitSettingsExpander(
                    expanded = backgroundPickerExpanded.value,
                    onClick = {
                        backgroundPickerExpanded.value = !backgroundPickerExpanded.value
                    },
                    title = LocalStrings.current.controls.inputs.common.color,
                    icon = FluentIcons.Color,
                    cornerRadius = 0.dp
                ) {
                    val uikitColors = UIKitSystemColors
                    val color = remember { mutableStateOf((buttonBackground.value ?: uikitColors.controlAccentColor).toHsv()) }
                    LaunchedEffect(color.value) {
                        buttonBackground.value = color.value.getColor()
                    }

                    UIKitHSVColorPicker(
                        color = color.value,
                        onColorChange = {
                            color.value = it
                        }
                    )
                }
            }
        }
    },
    object: ControlGalleryBasic(Pages.Controls_BasicInputs_ToggleSwitch) {
        private val buttonEnabled = mutableStateOf(true)
        private val buttonBackground = mutableStateOf<Color?>(null)

        override fun LazyListScope.description() {
            item {
                Text(
                    text = LocalStrings.current.controls.inputs.toggleSwitch.description,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )
            }
        }

        @Composable
        override fun ControlView() {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = LocalStrings.current.controls.inputs.toggleSwitch.switchDescription,
                    style = UIKitTypography.body,
                    color = UIKitColors.text.primary
                )

                Spacer(Modifier.height(UIKitSpacing.smallSpacing))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val checked = remember { mutableStateOf(false) }

                    UIKitToggleSwitch(
                        checked = checked.value,
                        enabled = buttonEnabled.value,
                        colors = UIKitToggleSwitchColors.default(
                            surfaceChecked = buttonBackground.value ?: UIKitColors.semantics.accent.primary,
                            borderChecked = buttonBackground.value ?: UIKitColors.semantics.accent.primary
                        ),
                        onCheckedChange = {
                            checked.value = it
                        }
                    )

                    Spacer(Modifier.width(UIKitSpacing.itemSpacing))

                    Text(
                        text = if (checked.value)
                            LocalStrings.current.controls.inputs.toggleSwitch.switchHintChecked
                        else LocalStrings.current.controls.inputs.toggleSwitch.switchHintUnchecked,
                        style = UIKitTypography.body,
                        color = UIKitColors.text.primary
                    )
                }
            }
        }

        @Composable
        override fun exampleCode(): String {
            return """
                val checked = remember { mutableStateOf(false) }
                UIKitToggleSwitch(
                    enabled = ${buttonEnabled.value},
                    checked = checked.value,
                    colors = UIKitToggleSwitchColors.default(
                        backgroundChecked = Color(0x${(buttonBackground.value ?: UIKitSystemColors.controlSurfaceColor).toArgb().toHexString(HexFormat.UpperCase)}),
                        borderChecked = Color(0x${(buttonBackground.value ?: UIKitSystemColors.controlSurfaceColor).toArgb().toHexString(HexFormat.UpperCase)})
                    ),
                    onCheckedChange = {
                        checked.value = it
                    }
                )
            """.trimIndent()
        }

        @Composable
        override fun UIKitCardScope.ControlOption() {
            SettingCard(
                title = LocalStrings.current.controls.inputs.common.enabled,
                icon = FluentIcons.checkmarkCircle(UIKitColors.text.primary, true),
                onClick = {
                    buttonEnabled.value = !buttonEnabled.value
                }
            ) {
                UIKitToggleSwitch(
                    checked = buttonEnabled.value,
                    onCheckedChange = {
                        buttonEnabled.value = it
                    }
                )
            }
            Divider()
            Item {
                val backgroundPickerExpanded = remember { mutableStateOf(false) }
                UIKitSettingsExpander(
                    expanded = backgroundPickerExpanded.value,
                    onClick = {
                        backgroundPickerExpanded.value = !backgroundPickerExpanded.value
                    },
                    title = LocalStrings.current.controls.inputs.common.color,
                    icon = FluentIcons.Color,
                    cornerRadius = 0.dp
                ) {
                    val uikitColors = UIKitColors
                    val color = remember { mutableStateOf((buttonBackground.value ?: uikitColors.semantics.accent.primary).toHsv()) }
                    LaunchedEffect(color.value) {
                        buttonBackground.value = color.value.getColor()
                    }

                    UIKitHSVColorPicker(
                        color = color.value,
                        onColorChange = {
                            color.value = it
                        }
                    )
                }
            }
        }
    }
)