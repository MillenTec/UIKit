package com.millentec.compose.uikit.views.pages

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.millentec.compose.uikit.BackHandler
import com.millentec.compose.uikit.component.flyout.UIKitSwipeableFlyoutState
import com.millentec.compose.uikit.component.input.UIKitHSVColorPicker
import com.millentec.compose.uikit.component.input.UIKitToggleSwitch
import com.millentec.compose.uikit.component.layout.UIKitBottomSheet
import com.millentec.compose.uikit.component.layout.UIKitGroupedCard
import com.millentec.compose.uikit.component.layout.UIKitHActionButtons
import com.millentec.compose.uikit.component.layout.UIKitSettingsExpander
import com.millentec.compose.uikit.component.media.UIKitIcon
import com.millentec.compose.uikit.component.media.modalUIKit
import com.millentec.compose.uikit.foundation.graphics.acrylicMaterialSource
import com.millentec.compose.uikit.foundation.graphics.contentColor
import com.millentec.compose.uikit.foundation.graphics.rememberAcrylicMaterialState
import com.millentec.compose.uikit.foundation.graphics.shadowUIKit
import com.millentec.compose.uikit.foundation.helper.UIKitInteraction
import com.millentec.compose.uikit.foundation.helper.clickableUIKit
import com.millentec.compose.uikit.foundation.helper.toHsv
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.icons.fluenticons.FluentIcons
import com.millentec.compose.uikit.icons.fluenticons.regular.dp20.*
import com.millentec.compose.uikit.navigation.UIKitNavigationAnimate
import com.millentec.compose.uikit.symbols.*
import com.millentec.compose.uikit.symbols.animate.*
import com.millentec.compose.uikit.symbols.builtin.arrow.ArrowCircle
import com.millentec.compose.uikit.symbols.builtin.graphic.Flash
import com.millentec.compose.uikit.symbols.builtin.graphic.Shapes
import com.millentec.compose.uikit.symbols.builtin.media.Play
import com.millentec.compose.uikit.symbols.builtin.systemui.Battery
import com.millentec.compose.uikit.symbols.draw.UIKitSymbolStyle
import com.millentec.compose.uikit.theme.*
import com.millentec.compose.uikit.theme.token.UIKitDefaultSize
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import com.millentec.compose.uikit.viewmodels.MainViewModel
import com.millentec.compose.uikit.views.LocalNavigationDockHeight
import com.millentec.compose.uikit.views.component.CommonSlider
import com.millentec.compose.uikit.views.component.StateSelector
import com.millentec.compose.uikit.views.pages.CommonSymbolStyle.*
import kotlin.math.ceil
import kotlin.math.floor

@Composable
@Preview
private fun Preview() {
    UIKitSymbolsGalleryPage(UIKitSymbols.entries, LocalStrings.current.designs.uikitSymbols.systemUiTitle)
}

private enum class CommonSymbolStyle {
    Monochrome,
    Hierarchical,
    MultiColor
}

private class CommonConfig(
    style: CommonSymbolStyle,
    tint: Color,
    backgroundColor: Color,
) {
    val symbolStyle: UIKitSymbolStyle
        get() = when (style.value) {
            Monochrome -> UIKitSymbolStyle.Monochrome(tint.value)
            Hierarchical -> UIKitSymbolStyle.Hierarchical(tint.value)
            MultiColor -> UIKitSymbolStyle.MultiColor
        }
    val style = mutableStateOf(style)
    val tint = mutableStateOf(tint)
    val backgroundColor = mutableStateOf(backgroundColor)
}

@Composable
fun UIKitSymbolsGalleryPage(
    symbols: UIKitSymbolSet,
    title: String,
) {
    val lazyGridState = rememberLazyGridState()
    val symbolPool = remember { UIKitSymbolPool() }
    val uikitTheme by rememberUpdatedState(UIKitTheme)
    val acrylicMaterialState = rememberAcrylicMaterialState()
    val commonConfig = remember { CommonConfig(
        style = Monochrome,
        tint = uikitTheme.colors.text.primary,
        backgroundColor = uikitTheme.colors.surface.surface
    ) }
    val symbolFilter = remember { mutableStateOf<(String, UIKitSymbol) -> Boolean>({ _, _ -> true }) }
    val symbolsFiltered = remember { mutableStateOf(symbols.filter(symbolPool, symbolFilter.value).toList()) }

    val commonOptionExpanded = remember { mutableStateOf(false) }
    val commonOptionState = remember { UIKitSwipeableFlyoutState() }

    val selectedSymbol = remember { mutableStateOf<UIKitSymbol?>(null) }
    val symbolConfig = remember(selectedSymbol.value) { SymbolConfig() }

    LaunchedEffect(symbolFilter.value) {
        selectedSymbol.value = null
    }

    LaunchedEffect(symbolFilter.value) {
        symbolsFiltered.value = symbols.filter(symbolPool, symbolFilter.value).toList()
    }

    BoxWithConstraints {
        Row {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .modalUIKit(commonOptionState)
            ) {
                CompositionLocalProvider(LocalIsModal provides (commonOptionState.progress.value > 0f)) {
                    AnimatedContent(
                        modifier = Modifier
                            .fillMaxSize()
                            .acrylicMaterialSource(acrylicMaterialState),
                        targetState = selectedSymbol.value,
                        transitionSpec = { UIKitNavigationAnimate.Default.jump }
                    ) { state ->
                        if (state != null && this@BoxWithConstraints.maxWidth <= 1024.dp) {
                            BackHandler { selectedSymbol.value = null }

                            Column {
                                Box(
                                    modifier = Modifier
                                        .padding(
                                            PaddingValues(
                                                top = UIKitSpacing.screenSideSpacing,
                                                start = UIKitDefaultSize.interactiveHotspot + UIKitSpacing.mediumSpacing + UIKitSpacing.screenSideSpacing,
                                                end = UIKitSpacing.screenSideSpacing
                                            ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current)
                                        )
                                        .fillMaxWidth()
                                        .height(UIKitDefaultSize.interactiveHotspot),
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    Text(
                                        text = state.name,
                                        style = UIKitTypography.headline,
                                        color = UIKitColors.text.primary
                                    )
                                }

                                SymbolView(
                                    symbol = state,
                                    commonConfig = commonConfig,
                                    paddingValues = PaddingValues(
                                        start = UIKitSpacing.screenSideSpacing,
                                        end = UIKitSpacing.screenSideSpacing,
                                        bottom = maxOf(
                                            LocalNavigationDockHeight.value + UIKitSpacing.screenSideSpacing,
                                            UIKitSpacing.screenSideSpacing
                                        )
                                    ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current),
                                )
                            }
                        } else if (state != null && this@BoxWithConstraints.maxWidth > 1024.dp) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                UIKitIcon(
                                    modifier = Modifier
                                        .fillMaxHeight(0.6f),
                                    symbol = state,
                                    contentDescription = LocalStrings.current.designs.uikitSymbols.preview,
                                    symbolStyle = commonConfig.symbolStyle,
                                    symbolEffect = UIKitSymbolEffect()
                                        .visibleEffect(symbolConfig.visible.value)
                                        .bounceEffect(symbolConfig.bounceTrigger.value)
                                        .variableColorEffect(symbolConfig.variableColorActive.value)
                                        .pulseEffect(symbolConfig.pulseActive.value)
                                        .progressibleEffect(symbolConfig.progress.value)
                                        .rotateEffect(symbolConfig.rotateAngle.value),
                                    weight = symbolConfig.weight.value
                                )
                            }
                        } else {
                            if (symbolsFiltered.value.isEmpty()) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(UIKitColors.surface.background),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    UIKitIcon(
                                        modifier = Modifier
                                            .size(
                                                minOf(
                                                    this@BoxWithConstraints.maxWidth,
                                                    this@BoxWithConstraints.maxHeight
                                                ) * 0.3f
                                            ),
                                        symbol = UIKitImageVectorSymbol(
                                            FluentIcons.dismissCircle(
                                                UIKitColors.semantics.negative.primary,
                                                true
                                            )
                                        ),
                                        symbolStyle = UIKitSymbolStyle.Monochrome(UIKitColors.semantics.negative.primary),
                                        contentDescription = "No Symbol Found"
                                    )

                                    Spacer(Modifier.height(UIKitSpacing.itemSpacing))

                                    Text(
                                        text = "No matching symbols found.",
                                        style = UIKitTypography.subtitle,
                                        color = UIKitColors.text.primary
                                    )

                                    Spacer(Modifier.height(UIKitSpacing.itemSpacing))

                                    Text(
                                        text = buildAnnotatedString {
                                            val text = "Try other keywords, or reset the keywords."
                                            val linkText = "reset the keywords"
                                            val linkMatch = linkText.toRegex().find(text)

                                            append("Try other keywords, or reset the keywords.")
                                            linkMatch?.let {
                                                addLink(
                                                    start = it.range.first,
                                                    end = it.range.last + 1,
                                                    clickable = LinkAnnotation.Clickable(
                                                        tag = "Reset keywords",
                                                        styles = TextLinkStyles(
                                                            style = SpanStyle(
                                                                color = UIKitColors.semantics.accent.secondary
                                                            )
                                                        ),
                                                        linkInteractionListener = {
                                                            symbolFilter.value = { _, _ -> true }
                                                        }
                                                    )
                                                )
                                            }
                                        },
                                        style = UIKitTypography.body,
                                        color = UIKitColors.text.secondary
                                    )
                                }
                            } else {
                                LazyVerticalGrid(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(UIKitColors.surface.background),
                                    contentPadding = PaddingValues(
                                        start = UIKitSpacing.screenSideSpacing,
                                        top = UIKitDefaultSize.interactiveHotspot + UIKitSpacing.screenSideSpacing + UIKitSpacing.mediumSpacing,
                                        end = UIKitSpacing.screenSideSpacing,
                                        bottom = maxOf(
                                            LocalNavigationDockHeight.value + UIKitSpacing.screenSideSpacing,
                                            UIKitSpacing.screenSideSpacing
                                        )
                                    ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current),
                                    state = lazyGridState,
                                    columns = GridCells.Adaptive(128.dp)
                                ) {
                                    item(span = { GridItemSpan(maxLineSpan) }) {
                                        Text(
                                            text = title,
                                            style = UIKitTypography.largeTitle,
                                            color = UIKitColors.text.primary
                                        )
                                    }

                                    item(span = { GridItemSpan(maxLineSpan) }) {
                                        Spacer(Modifier.height(UIKitSpacing.titleSpacing))
                                    }

                                    items(symbolsFiltered.value.size) {
                                        Column(
                                            modifier = Modifier
                                                .padding(UIKitSpacing.smallSpacing)
                                                .clip(UIKitShapes.card)
                                                .background(commonConfig.backgroundColor.value)
                                                .clickableUIKit(
                                                    onClick = {
                                                        selectedSymbol.value = symbolsFiltered.value[it].second
                                                    },
                                                    indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                                                )
                                                .padding(UIKitSpacing.mediumSpacing),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                        ) {
                                            UIKitIcon(
                                                modifier = Modifier
                                                    .fillMaxWidth(),
                                                symbol = symbolsFiltered.value[it].second,
                                                contentDescription = symbolsFiltered.value[it].second.name,
                                                symbolEffect = null,
                                                symbolStyle = commonConfig.symbolStyle
                                            )

                                            Spacer(Modifier.height(UIKitSpacing.itemSpacing))

                                            Text(
                                                text = symbolsFiltered.value[it].second.name,
                                                style = UIKitTypography.body,
                                                color = UIKitColors.text.secondary,
                                                overflow = TextOverflow.Ellipsis,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .padding(
                                PaddingValues(
                                    top = UIKitSpacing.screenSideSpacing,
                                    start = UIKitSpacing.screenSideSpacing,
                                    end = UIKitSpacing.screenSideSpacing
                                ) + WindowInsets.safeDrawing.asPaddingValues()
                            )
                    ) {
                        UIKitHActionButtons(
                            acrylicEnabled = true,
                            acrylicState = acrylicMaterialState
                        ) {
                            Button(
                                symbol = UIKitImageVectorSymbol(FluentIcons.ChevronArrowLeft),
                                contentDescription = LocalStrings.current.designs.uikitSymbols.goBack,
                                onClick = {
                                    if (selectedSymbol.value != null)
                                        selectedSymbol.value = null
                                    else
                                        MainViewModel.navigation.goBack()
                                }
                            )
                        }

                        Spacer(Modifier.width(UIKitSpacing.mediumSpacing))

                        Row(
                            modifier = Modifier
                                .weight(1f),
                            horizontalArrangement = Arrangement.End
                        ) {
                            UIKitHActionButtons(
                                acrylicEnabled = true,
                                acrylicState = acrylicMaterialState,
                                horizontalArrangement = Arrangement.End
                            ) {
                                SearchBar(
                                    onSearch = { input ->
                                        symbolFilter.value = { _, symbol ->
                                            symbol.name.contains(input, ignoreCase = true)
                                                    || symbol.tags.any { it.contains(input, ignoreCase = true) }
                                        }
                                    }
                                )

                                Button(
                                    symbol = UIKitImageVectorSymbol(FluentIcons.options()),
                                    contentDescription = LocalStrings.current.designs.uikitSymbols.commonOptions,
                                    onClick = {
                                        commonOptionExpanded.value = !commonOptionExpanded.value
                                    }
                                )
                            }
                        }
                    }
                }

                if (this@BoxWithConstraints.maxWidth > 1024.dp) {
                    LazyColumn(
                        modifier = Modifier
                            .width(420.dp),
                        contentPadding = PaddingValues(UIKitSpacing.cardPadding)
                    ) {
                        if (selectedSymbol.value != null) {
                            selectedSymbol.value?.let { symbol ->
                                symbolOptions(
                                    commonConfig = commonConfig,
                                    symbol = symbol,
                                    config = symbolConfig
                                )
                            }
                        } else {
                            CommonOptions(
                                commonConfig,
                            )
                        }
                    }
                }
            }
        }

        UIKitBottomSheet(
            expanded = commonOptionExpanded.value,
            state = commonOptionState,
            title = LocalStrings.current.designs.fluentIcons.options.title,
            minHeight = this@BoxWithConstraints.maxHeight * 0.8f,
            maxHeight = this@BoxWithConstraints.maxHeight * 0.8f,
            onDismissRequest = {
                commonOptionExpanded.value = false
            }
        ) {
            LazyColumn(
                contentPadding = PaddingValues(UIKitSpacing.x2Spacing)
            ) {
                CommonOptions(commonConfig)
            }
        }
    }
}

@Composable
@Preview
private fun CommonOptionsPreview() {
    Box(
        modifier = Modifier
            .background(UIKitColors.surface.background)
    ) {
        val commonConfig = CommonConfig(
            style = Monochrome,
            tint = UIKitColors.semantics.accent.primary,
            backgroundColor = UIKitSystemColors.cardSurfaceColor,
        )
        LazyColumn(
            contentPadding = PaddingValues(UIKitSpacing.x2Spacing)
        ) {
            CommonOptions(
                commonConfig
            )
        }
    }
}

private fun LazyListScope.CommonOptions(
    state: CommonConfig,
    sampleSymbol: UIKitSymbol = UIKitSymbols.systemUI.Battery
) {
    item {
        val style = remember { mutableStateOf(state.style.value.ordinal) }

        LaunchedEffect(style.value) {
            state.style.value = CommonSymbolStyle.entries[style.value]
        }

        StateSelector(
            states = listOf(
                StateSelectorItem(LocalStrings.current.designs.uikitSymbols.styles.monochrome) {
                    UIKitIcon(
                        symbol = sampleSymbol,
                        contentDescription = LocalStrings.current.designs.uikitSymbols.example,
                        symbolStyle = UIKitSymbolStyle.Monochrome(state.tint.value),
                    )
                },
                StateSelectorItem(LocalStrings.current.designs.uikitSymbols.styles.hierarchical) {
                    UIKitIcon(
                        symbol = sampleSymbol,
                        contentDescription = LocalStrings.current.designs.uikitSymbols.example,
                        symbolStyle = UIKitSymbolStyle.Hierarchical(state.tint.value),
                    )
                },
                StateSelectorItem(LocalStrings.current.designs.uikitSymbols.styles.multiColor) {
                    UIKitIcon(
                        symbol = sampleSymbol,
                        contentDescription = LocalStrings.current.designs.uikitSymbols.example,
                        symbolStyle = UIKitSymbolStyle.MultiColor,
                    )
                }
            ),
            state = style
        )
    }

    item {
        Spacer(Modifier.height(UIKitSpacing.itemSpacing))
    }

    item {
        val tint = remember { mutableStateOf(state.tint.value.toHsv()) }

        LaunchedEffect(tint.value) {
            state.tint.value = tint.value.getColor()
        }

        UIKitGroupedCard {
            Item {
                val expanded = remember { mutableStateOf(false) }
                UIKitSettingsExpander(
                    expanded = expanded.value,
                    onClick = {
                        expanded.value = !expanded.value
                    },
                    title = LocalStrings.current.designs.uikitSymbols.tint,
                    icon = FluentIcons.Color,
                    cornerRadius = 0.dp
                ) {
                    UIKitHSVColorPicker(
                        color = tint.value,
                        onColorChange = {
                            tint.value = it
                        }
                    )

                    val itemHeight = 48.dp

                    val optionalColor = listOf(
                        OptionalColorInfo(UIKitColors.text.primary, LocalStrings.current.designs.fluentIcons.options.colors.primary),
                        OptionalColorInfo(UIKitColors.text.reversed, LocalStrings.current.designs.fluentIcons.options.colors.reversed),
                        OptionalColorInfo(UIKitColors.semantics.accent.primary, LocalStrings.current.designs.fluentIcons.options.colors.highlight),
                        OptionalColorInfo(UIKitColors.semantics.positive.primary, LocalStrings.current.designs.fluentIcons.options.colors.success),
                        OptionalColorInfo(UIKitColors.semantics.warning.primary, LocalStrings.current.designs.fluentIcons.options.colors.warning),
                        OptionalColorInfo(UIKitColors.semantics.negative.primary, LocalStrings.current.designs.fluentIcons.options.colors.error),
                    )

                    BoxWithConstraints {
                        LazyVerticalGrid(
                            modifier = Modifier
                                .height(
                                    (ceil(optionalColor.size / floor(maxWidth / 128.dp)) * itemHeight) + UIKitSpacing.smallSpacing * ceil(optionalColor.size / floor(maxWidth / 128.dp)) * 2
                                ),
                            columns = GridCells.Adaptive(128.dp),
                            userScrollEnabled = false
                        ) {
                            items(optionalColor.size) {
                                Box(
                                    modifier = Modifier
                                        .padding(UIKitSpacing.smallSpacing)
                                        .clip(UIKitShapes.card)
                                        .height(itemHeight)
                                        .background(optionalColor[it].color)
                                        .clickableUIKit(
                                            onClick = {
                                                tint.value = optionalColor[it].color.toHsv()
                                            },
                                            indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                                        ),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = optionalColor[it].name,
                                        style = UIKitTypography.body,
                                        color = optionalColor[it].color.contentColor(),
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Divider()
            Item {
                val background = remember { mutableStateOf(state.backgroundColor.value.toHsv()) }

                LaunchedEffect(background.value) {
                    state.backgroundColor.value = background.value.getColor()
                }

                val expanded = remember { mutableStateOf(false) }
                UIKitSettingsExpander(
                    expanded = expanded.value,
                    onClick = {
                        expanded.value = !expanded.value
                    },
                    title = LocalStrings.current.designs.fluentIcons.options.backgroundColor,
                    icon = FluentIcons.PaintBucket,
                    cornerRadius = 0.dp
                ) {
                    UIKitHSVColorPicker(
                        color = background.value,
                        onColorChange = {
                            background.value = it
                        }
                    )

                    Spacer(Modifier.height(UIKitSpacing.basicSpacing))

                    val itemHeight = 48.dp

                    val optionalColor = listOf(
                        OptionalColorInfo(UIKitColors.surface.background, LocalStrings.current.designs.fluentIcons.options.colors.primary),
                        OptionalColorInfo(UIKitSystemColors.cardSurfaceColor, LocalStrings.current.designs.fluentIcons.options.colors.secondary),
                        OptionalColorInfo(UIKitColors.semantics.accent.fourth, LocalStrings.current.designs.fluentIcons.options.colors.highlight),
                        OptionalColorInfo(UIKitColors.semantics.positive.fourth, LocalStrings.current.designs.fluentIcons.options.colors.success),
                        OptionalColorInfo(UIKitColors.semantics.warning.fourth, LocalStrings.current.designs.fluentIcons.options.colors.warning),
                        OptionalColorInfo(UIKitColors.semantics.negative.fourth, LocalStrings.current.designs.fluentIcons.options.colors.error),
                    )

                    BoxWithConstraints {
                        LazyVerticalGrid(
                            modifier = Modifier
                                .height(
                                    (ceil(optionalColor.size / floor(maxWidth / 128.dp)) * itemHeight) + UIKitSpacing.smallSpacing * ceil(optionalColor.size / floor(maxWidth / 128.dp)) * 2
                                ),
                            columns = GridCells.Adaptive(128.dp),
                            userScrollEnabled = false
                        ) {
                            items(optionalColor.size) {
                                Box(
                                    modifier = Modifier
                                        .padding(UIKitSpacing.smallSpacing)
                                        .clip(UIKitShapes.card)
                                        .height(itemHeight)
                                        .background(optionalColor[it].color)
                                        .clickableUIKit(
                                            onClick = {
                                                background.value = optionalColor[it].color.toHsv()
                                            },
                                            indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
                                        ),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = optionalColor[it].name,
                                        style = UIKitTypography.body,
                                        color = optionalColor[it].color.contentColor(),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private class SymbolConfig {
    val visible = mutableStateOf(true)
    val bounceTrigger = mutableStateOf(false)
    val rotateTrigger = mutableStateOf(false)
    val variableColorActive = mutableStateOf(false)
    val pulseActive = mutableStateOf(false)
    val progress = mutableStateOf(1f)
    val weight = mutableStateOf(1f)
    val rotateAngle = mutableStateOf(0f)
}

private fun LazyListScope.symbolOptions(
    commonConfig: CommonConfig,
    symbol: UIKitSymbol,
    config: SymbolConfig
) {
    item {
        UIKitGroupedCard {
            SettingCard(
                symbol = UIKitSymbols.graphic.Flash,
                title = LocalStrings.current.designs.uikitSymbols.effect.visible,
                onClick = {
                    config.visible.value = !config.visible.value
                }
            ) {
                UIKitToggleSwitch(
                    checked = config.visible.value,
                    onCheckedChange = { config.visible.value = it }
                )
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.VariableWeight } == true) {
                Divider()
                Item {
                    CommonSlider(
                        state = config.weight,
                        valueRange = 0f..2f,
                        iconStart = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.graphic.Shapes,
                                contentDescription = "Thin",
                                weight = 0.5f
                            )
                        },
                        iconEnd = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.graphic.Shapes,
                                contentDescription = "Bold",
                                weight = 1.5f
                            )
                        }
                    )
                }
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.Bounce } == true) {
                Divider()
                SettingCard(
                    title = LocalStrings.current.designs.uikitSymbols.effect.bounce,
                    symbol = UIKitSymbols.graphic.Flash,
                    onClick = {
                        config.bounceTrigger.value = !config.bounceTrigger.value
                    },
                    actionSymbol = UIKitSymbols.media.Play
                )
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.VariableColor } == true) {
                Divider()
                SettingCard(
                    title = LocalStrings.current.designs.uikitSymbols.effect.variableColor,
                    symbol = UIKitSymbols.graphic.Flash,
                    onClick = {
                        config.variableColorActive.value = !config.variableColorActive.value
                    }
                ) {
                    UIKitToggleSwitch(
                        checked = config.variableColorActive.value,
                        onCheckedChange = { config.variableColorActive.value = it }
                    )
                }
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.Pulse } == true) {
                Divider()
                SettingCard(
                    title = LocalStrings.current.designs.uikitSymbols.effect.pulse,
                    symbol = UIKitSymbols.graphic.Flash,
                    onClick = {
                        config.pulseActive.value = !config.pulseActive.value
                    }
                ) {
                    UIKitToggleSwitch(
                        checked = config.pulseActive.value,
                        onCheckedChange = { config.pulseActive.value = it }
                    )
                }
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.Progressable } == true) {
                Divider()
                Item {
                    CommonSlider(
                        state = config.progress,
                        iconStart = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.arrow.ArrowCircle,
                                symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.text.primary),
                                contentDescription = "Low Progress",
                                symbolEffect = UIKitSymbolEffect()
                                    .progressibleEffect(0.2f)
                            )
                        },
                        iconEnd = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.arrow.ArrowCircle,
                                symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.text.primary),
                                contentDescription = "Height Progress",
                                symbolEffect = UIKitSymbolEffect()
                                    .progressibleEffect(1f)
                            )
                        }
                    )
                }
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.DiscreteRotatable } == true) {
                Divider()
                SettingCard(
                    title = "Rotate",
                    symbol = UIKitSymbols.graphic.Flash,
                    onClick = {
                        config.rotateTrigger.value = !config.rotateTrigger.value
                    },
                    actionSymbol = UIKitSymbols.media.Play
                )
            }
            if (symbol.abilityStatement?.any { it is UIKitSymbolAbility.Rotatable } == true) {
                Divider()
                Item {
                    CommonSlider(
                        state = config.rotateAngle,
                        valueRange = 0f..360f,
                        iconStart = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.arrow.ArrowCircle,
                                symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.text.primary),
                                contentDescription = "Angle 0",
                                symbolEffect = UIKitSymbolEffect()
                                    .rotateEffect(0f)
                            )
                        },
                        iconEnd = {
                            UIKitIcon(
                                modifier = Modifier
                                    .size(UIKitTypography.body.lineHeight.value.dp),
                                symbol = UIKitSymbols.arrow.ArrowCircle,
                                symbolStyle = UIKitSymbolStyle.Hierarchical(UIKitColors.text.primary),
                                contentDescription = "Angle 135",
                                symbolEffect = UIKitSymbolEffect()
                                    .rotateEffect(135f)
                            )
                        }
                    )
                }
            }
        }
    }

    item {
        Spacer(Modifier.height(UIKitSpacing.sectionSpacing))

        Text(
            text = LocalStrings.current.designs.uikitSymbols.commonOptions,
            style = UIKitTypography.subtitle,
            color = UIKitColors.text.primary
        )

        Spacer(Modifier.height(UIKitSpacing.subheadSpacing))
    }

    CommonOptions(
        commonConfig,
        symbol
    )
}

@Composable
@Preview
private fun SymbolViewPreview() {
    Box(
        modifier = Modifier
            .background(UIKitColors.surface.background)
    ) {
        SymbolView(UIKitSymbols.systemUI.Battery, CommonConfig(
            style = Monochrome,
            tint = UIKitColors.semantics.accent.primary,
            backgroundColor = UIKitSystemColors.cardSurfaceColor
        ), PaddingValues(UIKitSpacing.screenSideSpacing))
    }
}

@Composable
private fun SymbolView(
    symbol: UIKitSymbol,
    commonConfig: CommonConfig,
    paddingValues: PaddingValues,
) {
    val symbolConfig = remember { SymbolConfig() }

    Column {
        Box(
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    start = paddingValues.calculateStartPadding(LocalLayoutDirection.current),
                    end = paddingValues.calculateEndPadding(LocalLayoutDirection.current),
                )
                .shadowUIKit(shadow = UIKitElevations.shadowL2, shape = UIKitShapes.card)
                .clip(UIKitShapes.card)
                .background(commonConfig.backgroundColor.value)
                .padding(UIKitSpacing.cardPadding)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            UIKitIcon(
                modifier = Modifier
                    .fillMaxWidth(0.6f),
                symbol = symbol,
                contentDescription = LocalStrings.current.designs.uikitSymbols.preview,
                symbolStyle = commonConfig.symbolStyle,
                symbolEffect = UIKitSymbolEffect()
                    .visibleEffect(symbolConfig.visible.value)
                    .bounceEffect(symbolConfig.bounceTrigger.value)
                    .variableColorEffect(symbolConfig.variableColorActive.value)
                    .pulseEffect(symbolConfig.pulseActive.value)
                    .progressibleEffect(symbolConfig.progress.value)
                    .rotateEffect(symbolConfig.rotateAngle.value),
                weight = symbolConfig.weight.value
            )
        }

        Spacer(Modifier.height(UIKitSpacing.sectionSpacing))

        LazyColumn(
            contentPadding = PaddingValues(
                start = paddingValues.calculateStartPadding(LocalLayoutDirection.current),
                end = paddingValues.calculateEndPadding(LocalLayoutDirection.current),
                bottom = paddingValues.calculateBottomPadding()
            )
        ) {
            symbolOptions(
                commonConfig = commonConfig,
                symbol = symbol,
                config = symbolConfig
            )
        }
    }
}