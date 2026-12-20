package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

//private data class IconInfo(
//    val iconName: String,
//    val iconSize: String,
//)
//
//private class OptionState(
//    initialTint: UIKitHSVColor,
//    initialBackground: UIKitHSVColor,
//    initialLayered: Boolean = false
//) {
//    val tintColor = mutableStateOf(initialTint)
//    val backgroundColor = mutableStateOf(initialBackground)
//    val isLayered = mutableStateOf(initialLayered)
//    val iconPreview = mutableStateOf<(@Composable BoxScope.() -> Unit)?>(null)
//    val extendedOptions = mutableStateOf<(@Composable ColumnScope.() -> Unit)?>(null)
//    val iconInfo = mutableStateOf<IconInfo?>(null)
//}
//
//@Composable
//@Preview
//private fun OptionsWindowPreview() {
//    val optionState = OptionState(
//        initialTint = UIKitColors.text.primary.toHsv(),
//        initialBackground = UIKitSystemColors.cardSurfaceColor.toHsv()
//    )
//
//    optionState.iconPreview.value = {
//        BoxWithConstraints {
//            Icon(
//                modifier = Modifier
//                    .size(maxWidth * 0.6f),
//                imageVector = FluentIcons.Symbols,
//                contentDescription = null,
//                tint = optionState.tintColor.value.getColor(),
//            )
//        }
//    }
//
//    optionState.iconInfo.value = IconInfo(
//        iconName = "Symbols",
//        iconSize = "20 x 20"
//    )
//
//    OptionsWindow(
//        optionState
//    )
//}
//
data class OptionalColorInfo(
    val color: Color,
    val name: String
)
//
//@Composable
//private fun OptionsWindow(
//    state: OptionState,
//) {
//    val tintColorPickerExpanded = remember { mutableStateOf(false) }
//    val backgroundColorPickerExpanded = remember { mutableStateOf(false) }
//
//    LazyColumn(
//        modifier = Modifier
//            .fillMaxSize(),
//        contentPadding = PaddingValues(UIKitSpacing.x2Spacing)
//    ) {
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .animateContentSize(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular
//                        )
//                    )
//            ) {
//                AnimatedVisibility(
//                    visible = state.iconPreview.value != null,
//                    enter = fadeIn(animationSpec = tween(UIKitMotions.transformRegular)),
//                    exit = fadeOut(animationSpec = tween(UIKitMotions.transformRegular))
//                ) {
//                    Column {
//                        Box(
//                            modifier = Modifier
//                                .clip(UIKitShapes.card)
//                                .fillMaxWidth()
//                                .background(UIKitSystemColors.cardSurfaceColor)
//                                .padding(UIKitSpacing.mediumSpacing),
//                            contentAlignment = Alignment.Center,
//                            content = state.iconPreview.value ?: {}
//                        )
//
//                        Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//                    }
//                }
//            }
//        }
//
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .animateContentSize(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular
//                        )
//                    )
//            ) {
//                AnimatedVisibility(
//                    visible = state.iconPreview.value != null,
//                    enter = fadeIn(animationSpec = tween(UIKitMotions.transformRegular)),
//                    exit = fadeOut(animationSpec = tween(UIKitMotions.transformRegular))
//                ) {
//                    Column {
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically,
//                        ) {
//                            Text(
//                                text = LocalStrings.current.designs.fluentIcons.options.info,
//                                style = UIKitTypography.body,
//                                color = UIKitColors.text.secondary
//                            )
//
//                            Spacer(Modifier.width(UIKitSpacing.basicSpacing))
//
//                            HorizontalDivider(
//                                thickness = 1.dp,
//                                color = UIKitColors.stroke.primary
//                            )
//                        }
//
//                        Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//                    }
//                }
//            }
//        }
//
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .animateContentSize(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular
//                        )
//                    )
//            ) {
//                AnimatedVisibility(
//                    visible = state.iconPreview.value != null,
//                    enter = fadeIn(animationSpec = tween(UIKitMotions.transformRegular)),
//                    exit = fadeOut(animationSpec = tween(UIKitMotions.transformRegular))
//                ) {
//                    UIKitGroupedCard {
//                        SettingCard(
//                            icon = FluentIcons.Tag,
//                            title = LocalStrings.current.designs.fluentIcons.options.name,
//                            onClick = {}
//                        ) {
//                            Text(
//                                text = state.iconInfo.value?.iconName ?: LocalStrings.current.designs.fluentIcons.options.unknown,
//                                style = UIKitTypography.body,
//                                color = UIKitColors.text.secondary
//                            )
//                        }
//                        Divider()
//                        SettingCard(
//                            icon = FluentIcons.Resize,
//                            title = LocalStrings.current.designs.fluentIcons.options.size,
//                            onClick = {}
//                        ) {
//                            Text(
//                                text = state.iconInfo.value?.iconSize ?: LocalStrings.current.designs.fluentIcons.options.unknown,
//                                style = UIKitTypography.body,
//                                color = UIKitColors.text.secondary
//                            )
//                        }
//                    }
//
//                    Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//                }
//            }
//        }
//
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .animateContentSize(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular
//                        )
//                    )
//            ) {
//                AnimatedVisibility(
//                    visible = state.extendedOptions.value != null,
//                    enter = fadeIn(animationSpec = tween(UIKitMotions.transformRegular)),
//                    exit = fadeOut(animationSpec = tween(UIKitMotions.transformRegular))
//                ) {
//                    Row(
//                        verticalAlignment = Alignment.CenterVertically,
//                    ) {
//                        Text(
//                            text = LocalStrings.current.designs.fluentIcons.options.extension,
//                            style = UIKitTypography.body,
//                            color = UIKitColors.text.secondary
//                        )
//
//                        Spacer(Modifier.width(UIKitSpacing.basicSpacing))
//
//                        HorizontalDivider(
//                            thickness = 1.dp,
//                            color = UIKitColors.stroke.primary
//                        )
//                    }
//
//                    Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//                }
//            }
//        }
//
//        item {
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .animateContentSize(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular
//                        )
//                    )
//            ) {
//                AnimatedVisibility(
//                    visible = state.extendedOptions.value != null,
//                    enter = fadeIn(animationSpec = tween(UIKitMotions.transformRegular)),
//                    exit = fadeOut(animationSpec = tween(UIKitMotions.transformRegular))
//                ) {
//                    Column {
//                        Column(
//                            content = state.extendedOptions.value ?: {}
//                        )
//
//                        Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//                    }
//                }
//            }
//        }
//
//        item {
//            Row(
//                verticalAlignment = Alignment.CenterVertically,
//            ) {
//                Text(
//                    text = LocalStrings.current.designs.fluentIcons.options.general,
//                    style = UIKitTypography.body,
//                    color = UIKitColors.text.secondary
//                )
//
//                Spacer(Modifier.width(UIKitSpacing.basicSpacing))
//
//                HorizontalDivider(
//                    thickness = 1.dp,
//                    color = UIKitColors.stroke.primary
//                )
//            }
//
//            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//        }
//
//        item {
//            UIKitSettingCard(
//                icon = FluentIcons.layerDiagonal(UIKitColors.text.primary, true),
//                title = LocalStrings.current.designs.fluentIcons.options.layeredIcon,
//                onClick = {
//                    state.isLayered.value = !state.isLayered.value
//                }
//            ) {
//                UIKitToggleSwitch(
//                    checked = state.isLayered.value,
//                    onCheckedChange = {
//                        state.isLayered.value = it
//                    }
//                )
//            }
//
//            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//        }
//
//        item {
//            UIKitSettingsExpander(
//                expanded = tintColorPickerExpanded.value,
//                onClick = {
//                    tintColorPickerExpanded.value = !tintColorPickerExpanded.value
//                },
//                title = LocalStrings.current.designs.fluentIcons.options.tintColor,
//                icon = FluentIcons.PaintBrush
//            ) {
//                UIKitHSVColorPicker(
//                    color = state.tintColor.value,
//                    onColorChange = {
//                        state.tintColor.value = it
//                    }
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                val itemHeight = 48.dp
//
//                val optionalColor = listOf(
//                    OptionalColorInfo(UIKitColors.text.primary, LocalStrings.current.designs.fluentIcons.options.colors.primary),
//                    OptionalColorInfo(UIKitColors.text.reversed, LocalStrings.current.designs.fluentIcons.options.colors.reversed),
//                    OptionalColorInfo(UIKitColors.semantics.accent.primary, LocalStrings.current.designs.fluentIcons.options.colors.highlight),
//                    OptionalColorInfo(UIKitColors.semantics.positive.primary, LocalStrings.current.designs.fluentIcons.options.colors.success),
//                    OptionalColorInfo(UIKitColors.semantics.warning.primary, LocalStrings.current.designs.fluentIcons.options.colors.warning),
//                    OptionalColorInfo(UIKitColors.semantics.negative.primary, LocalStrings.current.designs.fluentIcons.options.colors.error),
//                )
//
//                BoxWithConstraints {
//                    LazyVerticalGrid(
//                        modifier = Modifier
//                            .height(
//                                (ceil(optionalColor.size / floor(maxWidth / 128.dp)) * itemHeight) + UIKitSpacing.smallSpacing * ceil(optionalColor.size / floor(maxWidth / 128.dp)) * 2
//                            ),
//                        columns = GridCells.Adaptive(128.dp),
//                        userScrollEnabled = false
//                    ) {
//                        items(optionalColor.size) {
//                            Box(
//                                modifier = Modifier
//                                    .padding(UIKitSpacing.smallSpacing)
//                                    .clip(UIKitShapes.card)
//                                    .height(itemHeight)
//                                    .background(optionalColor[it].color)
//                                    .clickableUIKit(
//                                        onClick = {
//                                            state.tintColor.value = optionalColor[it].color.toHsv()
//                                        },
//                                        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
//                                    ),
//                                contentAlignment = Alignment.Center,
//                            ) {
//                                Text(
//                                    text = optionalColor[it].name,
//                                    style = UIKitTypography.body,
//                                    color = optionalColor[it].color.contentColor(),
//                                )
//                            }
//                        }
//                    }
//                }
//            }
//
//            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//        }
//
//        item {
//            UIKitSettingsExpander(
//                expanded = backgroundColorPickerExpanded.value,
//                onClick = {
//                    backgroundColorPickerExpanded.value = !backgroundColorPickerExpanded.value
//                },
//                title = LocalStrings.current.designs.fluentIcons.options.backgroundColor,
//                icon = FluentIcons.PaintBucket
//            ) {
//                UIKitHSVColorPicker(
//                    color = state.backgroundColor.value,
//                    onColorChange = {
//                        state.backgroundColor.value = it
//                    }
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                val itemHeight = 48.dp
//
//                val optionalColor = listOf(
//                    OptionalColorInfo(UIKitColors.surface.background, LocalStrings.current.designs.fluentIcons.options.colors.primary),
//                    OptionalColorInfo(UIKitSystemColors.cardSurfaceColor, LocalStrings.current.designs.fluentIcons.options.colors.secondary),
//                    OptionalColorInfo(UIKitColors.semantics.accent.fourth, LocalStrings.current.designs.fluentIcons.options.colors.highlight),
//                    OptionalColorInfo(UIKitColors.semantics.positive.fourth, LocalStrings.current.designs.fluentIcons.options.colors.success),
//                    OptionalColorInfo(UIKitColors.semantics.warning.fourth, LocalStrings.current.designs.fluentIcons.options.colors.warning),
//                    OptionalColorInfo(UIKitColors.semantics.negative.fourth, LocalStrings.current.designs.fluentIcons.options.colors.error),
//                )
//
//                BoxWithConstraints {
//                    LazyVerticalGrid(
//                        modifier = Modifier
//                            .height(
//                                (ceil(optionalColor.size / floor(maxWidth / 128.dp)) * itemHeight) + UIKitSpacing.smallSpacing * ceil(optionalColor.size / floor(maxWidth / 128.dp)) * 2
//                            ),
//                        columns = GridCells.Adaptive(128.dp),
//                        userScrollEnabled = false
//                    ) {
//                        items(optionalColor.size) {
//                            Box(
//                                modifier = Modifier
//                                    .padding(UIKitSpacing.smallSpacing)
//                                    .clip(UIKitShapes.card)
//                                    .height(itemHeight)
//                                    .background(optionalColor[it].color)
//                                    .clickableUIKit(
//                                        onClick = {
//                                            state.backgroundColor.value = optionalColor[it].color.toHsv()
//                                        },
//                                        indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
//                                    ),
//                                contentAlignment = Alignment.Center,
//                            ) {
//                                Text(
//                                    text = optionalColor[it].name,
//                                    style = UIKitTypography.body,
//                                    color = optionalColor[it].color.contentColor(),
//                                )
//                            }
//                        }
//                    }
//                }
//            }
//
//            Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//        }
//    }
//}
//
//@Composable
//@Preview
//private fun IconItemPreview() {
//    Box(
//        modifier = Modifier
//            .size(128.dp)
//    ) {
//        IconItem(
//            title = "Icon",
//            onClick = {},
//            background = UIKitSystemColors.cardSurfaceColor,
//        ) {
//            Icon(
//                modifier = Modifier
//                    .fillMaxSize(),
//                imageVector = FluentIcons.Tag,
//                contentDescription = null,
//                tint = UIKitColors.text.primary
//            )
//        }
//    }
//}
//
//@Composable
//private fun IconItem(
//    title: String,
//    onClick: () -> Unit,
//    background: Color,
//    content: @Composable () -> Unit,
//) {
//    Column(
//        modifier = Modifier
//            .aspectRatio(1f)
//            .padding(UIKitSpacing.smallSpacing)
//            .clip(UIKitShapes.card)
//            .background(background)
//            .clickableUIKit(
//                onClick = onClick,
//                indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
//            )
//            .padding(UIKitSpacing.mediumSpacing),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Box(
//            modifier = Modifier
//                .weight(1f)
//        ) {
//            content()
//        }
//
//        Spacer(Modifier.height(UIKitSpacing.smallSpacing))
//
//        Text(
//            text = title,
//            style = UIKitTypography.body,
//            color = UIKitColors.text.primary,
//            maxLines = 1,
//            overflow = TextOverflow.Ellipsis
//        )
//    }
//}
//
//@Composable
//@Preview
//fun IconGalleryPage() {
//    val uikitTheme = UIKitTheme
//    val acrylicMaterialsState = rememberAcrylicMaterialState()
//    val optionsState = remember { OptionState(
//        initialTint = uikitTheme.colors.semantics.accent.primary.toHsv(),
//        initialBackground = uikitTheme.colors.surface.surface.toHsv()
//    ) }
//    val iconLists = remember { mutableStateOf(IconGalleryList(
//        optionsState.tintColor.value.getColor(),
//        optionsState.isLayered.value
//    )) }
//    val checkedIconIndex = remember { mutableStateOf<Int?>(null) }
//    val bottomSheetState = remember { UIKitSwipeableFlyoutState() }
//    val animatableIconList = remember { makeAnimatableIconList(optionsState) }
//    val bottomSheetExpanded = remember { mutableStateOf(false) }
//
//    LaunchedEffect(optionsState.isLayered.value, optionsState.tintColor.value) {
//        iconLists.value = IconGalleryList(
//            optionsState.tintColor.value.getColor(),
//            optionsState.isLayered.value
//        )
//    }
//
//    LaunchedEffect(checkedIconIndex.value) {
//        optionsState.extendedOptions.value = null
//        optionsState.iconPreview.value = if (checkedIconIndex.value == null) null else {
//            val icon = if ((checkedIconIndex.value ?: return@LaunchedEffect) < iconLists.value.regularIconsList.size) {
//                iconLists.value.regularIconsList.getOrNull(checkedIconIndex.value ?: return@LaunchedEffect) ?: return@LaunchedEffect
//            } else {
//                iconLists.value.filledIconsList.getOrNull((checkedIconIndex.value ?: return@LaunchedEffect) - iconLists.value.regularIconsList.size) ?: return@LaunchedEffect
//            }
//            optionsState.iconInfo.value = IconInfo(
//                iconName = icon.name,
//                iconSize = "${icon.defaultWidth.value.toString().removeSuffix(".0")} x ${icon.defaultHeight.value.toString().removeSuffix(".0")}",
//            );
//            {
//                BoxWithConstraints {
//                    Icon(
//                        modifier = Modifier
//                            .size(maxWidth * 0.6f),
//                        // 为保证能够被重组故需如此
//                        imageVector = if ((checkedIconIndex.value ?: return@BoxWithConstraints) < iconLists.value.regularIconsList.size) {
//                            iconLists.value.regularIconsList.getOrNull(checkedIconIndex.value ?: return@BoxWithConstraints) ?: return@BoxWithConstraints
//                        } else {
//                            iconLists.value.filledIconsList.getOrNull((checkedIconIndex.value ?: return@BoxWithConstraints) - iconLists.value.regularIconsList.size) ?: return@BoxWithConstraints
//                        },
//                        contentDescription = null,
//                        tint = optionsState.tintColor.value.getColor(),
//                    )
//                }
//            }
//        }
//    }
//
//    BoxWithConstraints {
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(UIKitColors.surface.background)
//                .uikitBottomSheetCollaborativeAnimation(
//                    state = bottomSheetState,
//                    blurEffectEnabled = AppTheme.useAcrylic.collectAsState().value
//                )
//        ) {
//            Row {
//                LazyVerticalGrid(
//                    modifier = Modifier
//                        .weight(1f)
//                        .acrylicMaterialSource(acrylicMaterialsState),
//                    columns = GridCells.Adaptive(minSize = 128.dp),
//                    contentPadding = PaddingValues(
//                        start = UIKitSpacing.screenSideSpacing,
//                        top = UIKitSpacing.screenSideSpacing,
//                        end = UIKitSpacing.screenSideSpacing,
//                        bottom = maxOf(
//                            LocalNavigationDockHeight.value + UIKitSpacing.screenSideSpacing,
//                            UIKitSpacing.screenSideSpacing
//                        )
//                    ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current)
//                ) {
//                    item(span = { GridItemSpan(maxLineSpan) }) {
//                        Text(
//                            text = LocalStrings.current.designs.fluentIcons.title,
//                            style = UIKitTypography.largeTitle,
//                            color = UIKitColors.text.primary
//                        )
//
//                        Spacer(Modifier.height(UIKitSpacing.titleSpacing))
//                    }
//
//                    item(span = { GridItemSpan(maxLineSpan) }) {
//                        Column {
//                            Text(
//                                text = LocalStrings.current.designs.fluentIcons.regularIcons,
//                                style = UIKitTypography.subtitle,
//                                color = UIKitColors.text.secondary
//                            )
//
//                            Spacer(Modifier.height(UIKitSpacing.subheadSpacing))
//                        }
//                    }
//
//                    items(iconLists.value.regularIconsList.size) {
//                        val icon = iconLists.value.regularIconsList.getOrNull(it)
//
//                        IconItem(
//                            title = icon?.name ?: LocalStrings.current.designs.fluentIcons.options.unknown,
//                            onClick = {
//                                checkedIconIndex.value = it
//                                if (this@BoxWithConstraints.maxWidth <= 1024.dp) bottomSheetExpanded.value = true
//                            },
//                            background = optionsState.backgroundColor.value.getColor()
//                        ) {
//                            if (icon != null) {
//                                Icon(
//                                    modifier = Modifier
//                                        .fillMaxSize(),
//                                    imageVector = icon,
//                                    contentDescription = icon.name,
//                                    tint = optionsState.tintColor.value.getColor()
//                                )
//                            }
//                        }
//                    }
//
//                    item(span = { GridItemSpan(maxLineSpan) }) {
//                        Column {
//                            Spacer(Modifier.height(UIKitSpacing.sectionSpacing))
//
//                            Text(
//                                text = LocalStrings.current.designs.fluentIcons.filledIcons,
//                                style = UIKitTypography.subtitle,
//                                color = UIKitColors.text.secondary
//                            )
//
//                            Spacer(Modifier.height(UIKitSpacing.subheadSpacing))
//                        }
//                    }
//
//                    items(iconLists.value.filledIconsList.size) {
//                        val icon = iconLists.value.filledIconsList.getOrNull(it)
//
//                        IconItem(
//                            title = icon?.name ?: LocalStrings.current.designs.fluentIcons.options.unknown,
//                            onClick = {
//                                checkedIconIndex.value = it + iconLists.value.regularIconsList.size
//                                if (this@BoxWithConstraints.maxWidth <= 1024.dp) bottomSheetExpanded.value = true
//                            },
//                            background = optionsState.backgroundColor.value.getColor()
//                        ) {
//                            if (icon != null) {
//                                Icon(
//                                    modifier = Modifier
//                                        .fillMaxSize(),
//                                    imageVector = icon,
//                                    contentDescription = icon.name,
//                                    tint = optionsState.tintColor.value.getColor()
//                                )
//                            }
//                        }
//                    }
//
//                    item(span = { GridItemSpan(maxLineSpan) }) {
//                        Column {
//                            Spacer(Modifier.height(UIKitSpacing.sectionSpacing))
//
//                            Text(
//                                text = LocalStrings.current.designs.fluentIcons.animatableIcons,
//                                style = UIKitTypography.subtitle,
//                                color = UIKitColors.text.secondary
//                            )
//
//                            Spacer(Modifier.height(UIKitSpacing.subheadSpacing))
//                        }
//                    }
//
//                    items(animatableIconList.size) {
//                        val item = animatableIconList.getOrNull(it)
//                        val unknown = LocalStrings.current.designs.fluentIcons.options.unknown
//
//                        IconItem(
//                            title = item?.name ?: unknown,
//                            onClick = {
//                                optionsState.iconPreview.value = {
//                                    BoxWithConstraints {
//                                        item?.IconContent(
//                                            modifier = Modifier
//                                                .size(maxWidth * 0.6f)
//                                        )
//                                    }
//                                }
//                                optionsState.extendedOptions.value = {
//                                    item?.ExtendedOptions()
//                                }
//                                optionsState.iconInfo.value = IconInfo(
//                                    iconName = item?.name ?: unknown,
//                                    iconSize = item?.size ?: unknown,
//                                )
//                                if (this@BoxWithConstraints.maxWidth <= 1024.dp) bottomSheetExpanded.value = true
//                            },
//                            background = optionsState.backgroundColor.value.getColor()
//                        ) {
//                            item?.IconContent(
//                                modifier = Modifier
//                                    .fillMaxSize()
//                                    .aspectRatio(1f)
//                            )
//                        }
//                    }
//
//                    item(span = { GridItemSpan(maxLineSpan) }) {
//                        Spacer(Modifier.height(
//                            maxOf(
//                                LocalNavigationDockHeight.value + UIKitSpacing.screenSideSpacing,
//                                UIKitSpacing.x4Spacing
//                            )
//                        ))
//                    }
//                }
//
//                AnimatedVisibility(
//                    visible = this@BoxWithConstraints.maxWidth >= 1024.dp,
//                    enter = slideInHorizontally(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular,
//                            easing = FastOutSlowInEasing
//                        )
//                    ) {
//                        it
//                    },
//                    exit = slideOutHorizontally(
//                        animationSpec = tween(
//                            UIKitMotions.motionRegular,
//                            easing = FastOutSlowInEasing
//                        )
//                    ) {
//                        it
//                    }
//                ) {
//                    Column(
//                        modifier = Modifier
//                            .width(420.dp)
//                            .fillMaxHeight()
//                    ) {
//                        Spacer(Modifier.height(UIKitSpacing.screenSideSpacing + (WindowInsets.safeDrawing.getTop(LocalDensity.current) / LocalDensity.current.density).dp))
//
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically,
//                        ) {
//                            Icon(
//                                modifier = Modifier
//                                    .size(UIKitTypography.largeTitle.lineHeight.value.dp),
//                                imageVector = FluentIcons.options(UIKitColors.text.primary, true),
//                                contentDescription = LocalStrings.current.designs.fluentIcons.options.title,
//                                tint = UIKitColors.text.primary
//                            )
//
//                            Spacer(Modifier.width(UIKitSpacing.mediumSpacing))
//
//                            Text(
//                                text = LocalStrings.current.designs.fluentIcons.options.title,
//                                style = UIKitTypography.largeTitle,
//                                color = UIKitColors.text.primary
//                            )
//                        }
//
//                        OptionsWindow(
//                            optionsState
//                        )
//                    }
//                }
//            }
//
//            if (this@BoxWithConstraints.maxWidth <= 1024.dp) {
//                UIKitAdaptiveCornerContainer(
//                    modifier = Modifier
//                        .fillMaxSize(),
//                    state = rememberUIKitAdaptiveCornerContainerState(
//                        position = UIKitAlignment.TopEnd,
//                        expectHeight = UIKitDefaultSize.interactiveHotspot,
//                        expectWidth = UIKitDefaultSize.interactiveHotspot,
//                        fillWidth = false,
//                        fillHeight = false,
//                    ),
//                    acrylicEffectEnabled = AppTheme.useAcrylic.collectAsState().value,
//                    acrylicState = acrylicMaterialsState,
//                    onClick = {
//                        bottomSheetExpanded.value = true
//                    }
//                ) {
//                    Icon(
//                        modifier = Modifier
//                            .fillMaxSize(0.6f),
//                        imageVector = FluentIcons.options(UIKitColors.text.primary, true),
//                        contentDescription = LocalStrings.current.designs.fluentIcons.options.title,
//                        tint = UIKitColors.text.primary
//                    )
//                }
//            }
//        }
//
//        UIKitBottomSheet(
//            expanded = bottomSheetExpanded.value,
//            state = bottomSheetState,
//            maxHeight = this@BoxWithConstraints.maxHeight * 0.8f,
//            minHeight = this@BoxWithConstraints.maxHeight * 0.8f,
//            title = LocalStrings.current.designs.fluentIcons.options.title,
//            onDismissRequest = {
//                bottomSheetExpanded.value = false
//            }
//        ) {
//            OptionsWindow(
//                optionsState
//            )
//        }
//    }
//}
//
//private open class AnimatableIconItem(
//    val name: String,
//    val size: String,
//    initialProgress: Float = 0f,
//    initialLineWidth: Dp = 1.dp,
//    initialState: Int = 0,
//    initialGeneralOptionsState: OptionState,
//) {
//    // 几个属性, 故在基类中定义使用
//    val progressProperty = mutableStateOf(initialProgress)
//    val lineWidthProperty = mutableStateOf(initialLineWidth)
//    val stateProperty = mutableStateOf(initialState)
//    val generalOptionsStateProperty = initialGeneralOptionsState
//
//    @Composable
//    open fun IconContent(modifier: Modifier = Modifier) {}
//
//    @Composable
//    open fun ExtendedOptions() {}
//
//    @Composable
//    open fun CommonSlider(
//        state: MutableState<Float>,
//        iconStart: @Composable BoxScope.() -> Unit = {},
//        iconEnd: @Composable BoxScope.() -> Unit = {},
//        maxValue: Float = 1f,
//    ) {
//        val uikitTheme = UIKitTheme
//        val uikitMotions = UIKitMotions
//        val isAnimatedChange = remember { mutableStateOf(false) }
//        val value = remember { mutableStateOf(state.value) }
//        val valueAnimated = remember { Animatable(
//            initialValue = value.value,
//            typeConverter = Float.VectorConverter,
//        ) }
//
//        LaunchedEffect(value.value) {
//            if (isAnimatedChange.value) {
//                valueAnimated.animateTo(
//                    targetValue = value.value,
//                    animationSpec = tween(
//                        uikitMotions.motionRegular,
//                        easing = FastOutSlowInEasing
//                    )
//                )
//            } else {
//                valueAnimated.snapTo(value.value)
//            }
//        }
//
//        LaunchedEffect(valueAnimated.value) {
//            state.value = valueAnimated.value
//        }
//
//        Row(
//            modifier = Modifier
//                .clip(UIKitShapes.card)
//                .fillMaxWidth()
//                .background(UIKitSystemColors.cardSurfaceColor)
//                .padding(UIKitSpacing.basicSpacing)
//        ) {
//            Box(
//                modifier = Modifier
//                    .size(UIKitTypography.body.lineHeight.value.dp),
//                contentAlignment = Alignment.Center,
//                content = iconStart
//            )
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            UIKitSlider(
//                modifier = Modifier
//                    .weight(1f),
//                value = value.value,
//                valueRange = 0f..maxValue,
//                onValueChange = { v, type ->
//                    isAnimatedChange.value = type != UIKitSliderChangeType.ThumbDrag
//                    value.value = v
//                },
//            )
//
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            Box(
//                modifier = Modifier
//                    .size(UIKitTypography.body.lineHeight.value.dp),
//                contentAlignment = Alignment.Center,
//                content = iconEnd
//            )
//        }
//    }
//
//    @Composable
//    open fun ProgressSlider() {
//        val uikitColors = UIKitColors
//        val uikitMotions = UIKitMotions
//        val isAnimatedChange = remember { mutableStateOf(false) }
//        val progress = remember { mutableStateOf(progressProperty.value) }
//        val progressAnimated = remember { Animatable(
//            initialValue = progress.value,
//            typeConverter = Float.VectorConverter,
//        ) }
//
//        LaunchedEffect(progress.value) {
//            if (isAnimatedChange.value) {
//                progressAnimated.animateTo(
//                    targetValue = progress.value,
//                    animationSpec = tween(
//                        uikitMotions.motionRegular,
//                        easing = FastOutSlowInEasing
//                    )
//                )
//            } else {
//                progressAnimated.snapTo(progress.value)
//            }
//        }
//
//        LaunchedEffect(progressAnimated.value) {
//            progressProperty.value = progressAnimated.value
//        }
//
//        @Composable
//        fun arc(progress: Float) {
//            Canvas(
//                modifier = Modifier
//                    .size(UIKitTypography.body.lineHeight.value.dp)
//                    .aspectRatio(1f)
//            ) {
//                scale(
//                    scale = size.width / 20.dp.toPx()
//                ) {
//                    translate(
//                        top = size.height / 2 - 15.dp.toPx() / 2,
//                        left = size.width / 2 - 15.dp.toPx() / 2
//                    ) {
//                        drawArc(
//                            color = uikitColors.text.primary.copy(0.3f),
//                            startAngle = -90f,
//                            sweepAngle = 360f,
//                            useCenter = false,
//                            size = Size(
//                                width = 15.dp.toPx(),
//                                height = 15.dp.toPx()
//                            ),
//                            style = Stroke(
//                                width = 1.dp.toPx(),
//                                cap = StrokeCap.Round
//                            )
//                        )
//
//                        drawArc(
//                            color = uikitColors.text.primary,
//                            startAngle = -90f,
//                            sweepAngle = progress.coerceIn(0f..1f) * 360f,
//                            useCenter = false,
//                            size = Size(
//                                width = 15.dp.toPx(),
//                                height = 15.dp.toPx()
//                            ),
//                            style = Stroke(
//                                width = 1.dp.toPx(),
//                                cap = StrokeCap.Round
//                            )
//                        )
//                    }
//                }
//            }
//        }
//
//        Row(
//            modifier = Modifier
//                .clip(UIKitShapes.card)
//                .fillMaxWidth()
//                .background(UIKitSystemColors.cardSurfaceColor)
//                .padding(UIKitSpacing.basicSpacing)
//        ) {
//            arc(0.2f)
//
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            UIKitSlider(
//                modifier = Modifier
//                    .weight(1f),
//                value = progress.value,
//                onValueChange = { value, type ->
//                    isAnimatedChange.value = type != UIKitSliderChangeType.ThumbDrag
//                    progress.value = value
//                },
//            )
//
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            arc(0.8f)
//        }
//    }
//
//    @Composable
//    open fun LineWidthSlider() {
//        val uikitTheme = UIKitTheme
//        val uikitMotions = UIKitMotions
//        val isAnimatedChange = remember { mutableStateOf(false) }
//        val lineWidth = remember { mutableStateOf(lineWidthProperty.value) }
//        val lineWidthAnimated = remember { Animatable(
//            initialValue = lineWidth.value,
//            typeConverter = Dp.VectorConverter,
//        ) }
//
//        LaunchedEffect(lineWidth.value) {
//            if (isAnimatedChange.value) {
//                lineWidthAnimated.animateTo(
//                    targetValue = lineWidth.value,
//                    animationSpec = tween(
//                        uikitMotions.motionRegular,
//                        easing = FastOutSlowInEasing
//                    )
//                )
//            } else {
//                lineWidthAnimated.snapTo(lineWidth.value)
//            }
//        }
//
//        LaunchedEffect(lineWidthAnimated.value) {
//            lineWidthProperty.value = lineWidthAnimated.value
//        }
//
//        Row(
//            modifier = Modifier
//                .clip(UIKitShapes.card)
//                .fillMaxWidth()
//                .background(UIKitSystemColors.cardSurfaceColor)
//                .padding(UIKitSpacing.basicSpacing)
//        ) {
//            Icon(
//                modifier = Modifier
//                    .size(UIKitTypography.body.lineHeight.value.dp),
//                imageVector = FluentIcons.ResizableIcons.shapes(UIKitColors.text.primary, true, 0.5f),
//                contentDescription = LocalStrings.current.designs.fluentIcons.thin,
//                tint = UIKitColors.text.primary,
//            )
//
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            UIKitSlider(
//                modifier = Modifier
//                    .weight(1f),
//                value = lineWidth.value.value,
//                hasTick = true,
//                tickStep = 0.5f,
//                adsorbedOntoTick = false,
//                valueRange = 0.5f..3f,
//                onValueChange = { value, type ->
//                    isAnimatedChange.value = type != UIKitSliderChangeType.ThumbDrag
//                    lineWidth.value = value.dp
//                },
//            )
//
//            Spacer(Modifier.width(UIKitSpacing.smallSpacing))
//
//            Icon(
//                modifier = Modifier
//                    .size(UIKitTypography.body.lineHeight.value.dp),
//                imageVector = FluentIcons.ResizableIcons.shapes(UIKitColors.text.primary, true, 1.5f),
//                contentDescription = LocalStrings.current.designs.fluentIcons.thin,
//                tint = UIKitColors.text.primary,
//            )
//        }
//    }
//
//    @Composable
//    open fun StateSelector(
//        states: List<StateSelectorItem>,
//        itemWidth: Dp = 148.dp
//    ) {
//        Row(
//            modifier = Modifier
//                .clip(UIKitShapes.card)
//                .fillMaxWidth()
//                .horizontalScroll(rememberScrollState())
//        ) {
//            states.forEachIndexed { index, item ->
//                Column(
//                    modifier = Modifier
//                        .padding(
//                            top = UIKitSpacing.basicSpacing,
//                            bottom = UIKitSpacing.basicSpacing,
//                            end = if (index == states.size - 1) 0.dp else UIKitSpacing.basicSpacing,
//                        )
//                        .clip(UIKitShapes.regular)
//                        .width(itemWidth)
//                        .background(UIKitSystemColors.cardSurfaceColor)
//                        .clickableUIKit(
//                            onClick = {
//                                stateProperty.value = index
//                            },
//                            indication = if (isDesktopOS()) null else UIKitInteraction.ripple()
//                        )
//                        .padding(UIKitSpacing.mediumSpacing),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Box(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .aspectRatio(1f),
//                        contentAlignment = Alignment.Center,
//                        content = item.statePreview
//                    )
//
//                    Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                    Text(
//                        text = item.state,
//                        style = UIKitTypography.body,
//                        color = UIKitColors.text.primary,
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis,
//                    )
//                }
//            }
//        }
//    }
//}
//
data class StateSelectorItem(
    val state: String,
    val statePreview: @Composable BoxScope.() -> Unit
)
//
//private fun makeAnimatableIconList(
//    providedOptionsState: OptionState
//) = listOf<AnimatableIconItem>(
//    object : AnimatableIconItem(
//        name = "ArrowCircle",
//        size = "20 x 20",
//        initialGeneralOptionsState = providedOptionsState
//    ) {
//        val resetProgressOnError = mutableStateOf(true)
//        val angle = mutableStateOf(0f)
//        val autoTint = mutableStateOf(true)
//
//        @Composable
//        override fun ExtendedOptions() {
//            Column {
//                StateSelector(
//                    states = listOf(
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.running) {
//                            FluentIcons.AnimatableIcons.ArrowCircle(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Running,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value,
//                                rotate = angle.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.stopped) {
//                            FluentIcons.AnimatableIcons.ArrowCircle(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Stopped,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value,
//                                rotate = angle.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.error) {
//                            FluentIcons.AnimatableIcons.ArrowCircle(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = if (resetProgressOnError.value) 0f else progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Error,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value,
//                                rotate = angle.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.success) {
//                            FluentIcons.AnimatableIcons.ArrowCircle(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Success,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value,
//                                rotate = angle.value
//                            )
//                        },
//                    )
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                CommonSlider(
//                    state = angle,
//                    iconStart = {
//                        Icon(
//                            modifier = Modifier
//                                .fillMaxSize()
//                                .rotate(0f),
//                            imageVector = FluentIcons.arrowCircleDown(UIKitColors.text.primary, true),
//                            contentDescription = LocalStrings.current.designs.fluentIcons.angle,
//                            tint = UIKitColors.text.primary,
//                        )
//                    },
//                    iconEnd = {
//                        Icon(
//                            modifier = Modifier
//                                .fillMaxSize()
//                                .rotate(225f),
//                            imageVector = FluentIcons.arrowCircleDown(UIKitColors.text.primary, true),
//                            contentDescription = LocalStrings.current.designs.fluentIcons.angle,
//                            tint = UIKitColors.text.primary,
//                        )
//                    },
//                    maxValue = 360f,
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                ProgressSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                LineWidthSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                UIKitGroupedCard {
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.resetProgressOnError,
//                        onClick = {
//                            resetProgressOnError.value = !resetProgressOnError.value
//                        },
//                        icon = FluentIcons.dismissCircle(UIKitColors.text.primary, true)
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = resetProgressOnError.value,
//                            onCheckedChange = { resetProgressOnError.value = it },
//                        )
//                    }
//                    Divider()
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.autoTint,
//                        onClick = {
//                            autoTint.value = !autoTint.value
//                        },
//                        icon = FluentIcons.PaintBrush
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = autoTint.value,
//                            onCheckedChange = { autoTint.value = it },
//                        )
//                    }
//                }
//            }
//        }
//
//        @Composable
//        override fun IconContent(modifier: Modifier) {
//            FluentIcons.AnimatableIcons.ArrowCircle(
//                modifier = modifier,
//                progress = progressProperty.value,
//                state = UIKitArrowCircleAnimateState.entries[stateProperty.value],
//                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                autoTint = autoTint.value,
//                resetProgressOnError = resetProgressOnError.value,
//                lineWidth = lineWidthProperty.value,
//                rotate = angle.value
//            )
//        }
//    },
//    object: AnimatableIconItem(
//        name = "Download",
//        size = "20 x 20",
//        initialGeneralOptionsState = providedOptionsState
//    ) {
//        val resetProgressOnError = mutableStateOf(true)
//        val autoTint = mutableStateOf(true)
//
//        @Composable
//        override fun ExtendedOptions() {
//            Column {
//                StateSelector(
//                    states = listOf(
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.running) {
//                            FluentIcons.AnimatableIcons.Download(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Running,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.stopped) {
//                            FluentIcons.AnimatableIcons.Download(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Stopped,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.error) {
//                            FluentIcons.AnimatableIcons.Download(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = if (resetProgressOnError.value) 0f else progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Error,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.success) {
//                            FluentIcons.AnimatableIcons.Download(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Success,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                    )
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                ProgressSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                LineWidthSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                UIKitGroupedCard {
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.resetProgressOnError,
//                        onClick = {
//                            resetProgressOnError.value = !resetProgressOnError.value
//                        },
//                        icon = FluentIcons.dismissCircle(UIKitColors.text.primary, true)
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = resetProgressOnError.value,
//                            onCheckedChange = { resetProgressOnError.value = it },
//                        )
//                    }
//                    Divider()
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.autoTint,
//                        onClick = {
//                            autoTint.value = !autoTint.value
//                        },
//                        icon = FluentIcons.PaintBrush
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = autoTint.value,
//                            onCheckedChange = { autoTint.value = it },
//                        )
//                    }
//                }
//            }
//        }
//
//        @Composable
//        override fun IconContent(modifier: Modifier) {
//            FluentIcons.AnimatableIcons.Download(
//                modifier = modifier,
//                progress = progressProperty.value,
//                state = UIKitArrowCircleAnimateState.entries[stateProperty.value],
//                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                autoTint = autoTint.value,
//                resetProgressOnError = resetProgressOnError.value,
//                lineWidth = lineWidthProperty.value,
//            )
//        }
//    },
//    object : AnimatableIconItem(
//        name = "Upload",
//        size = "20 x 20",
//        initialGeneralOptionsState = providedOptionsState
//    ) {
//        val resetProgressOnError = mutableStateOf(true)
//        val autoTint = mutableStateOf(true)
//
//        @Composable
//        override fun ExtendedOptions() {
//            Column {
//                StateSelector(
//                    states = listOf(
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.running) {
//                            FluentIcons.AnimatableIcons.Upload(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Running,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.stopped) {
//                            FluentIcons.AnimatableIcons.Upload(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Stopped,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.error) {
//                            FluentIcons.AnimatableIcons.Upload(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = if (resetProgressOnError.value) 0f else progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Error,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.success) {
//                            FluentIcons.AnimatableIcons.Upload(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                progress = progressProperty.value,
//                                state = UIKitArrowCircleAnimateState.Success,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                resetProgressOnError = resetProgressOnError.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                    )
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                ProgressSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                LineWidthSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                UIKitGroupedCard {
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.resetProgressOnError,
//                        onClick = {
//                            resetProgressOnError.value = !resetProgressOnError.value
//                        },
//                        icon = FluentIcons.dismissCircle(UIKitColors.text.primary, true)
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = resetProgressOnError.value,
//                            onCheckedChange = { resetProgressOnError.value = it },
//                        )
//                    }
//                    Divider()
//                    SettingCard(
//                        title = LocalStrings.current.designs.fluentIcons.options.autoTint,
//                        onClick = {
//                            autoTint.value = !autoTint.value
//                        },
//                        icon = FluentIcons.PaintBrush
//                    ) {
//                        UIKitToggleSwitch(
//                            checked = autoTint.value,
//                            onCheckedChange = { autoTint.value = it },
//                        )
//                    }
//                }
//            }
//        }
//
//        @Composable
//        override fun IconContent(modifier: Modifier) {
//            FluentIcons.AnimatableIcons.Upload(
//                modifier = modifier,
//                progress = progressProperty.value,
//                state = UIKitArrowCircleAnimateState.entries[stateProperty.value],
//                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                autoTint = autoTint.value,
//                resetProgressOnError = resetProgressOnError.value,
//                lineWidth = lineWidthProperty.value,
//            )
//        }
//    },
//    object : AnimatableIconItem(
//        name = "AddCircleFilled",
//        size = "20 x 20",
//        initialGeneralOptionsState = providedOptionsState
//    ) {
//        val autoTint = mutableStateOf(true)
//
//        @Composable
//        override fun ExtendedOptions() {
//            Column {
//                StateSelector(
//                    states = listOf(
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.add) {
//                            FluentIcons.AnimatableIcons.AddCircleFilled(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                state = UIKitAddCircleAnimateState.Add,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.error) {
//                            FluentIcons.AnimatableIcons.AddCircleFilled(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                state = UIKitAddCircleAnimateState.Error,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                        StateSelectorItem(LocalStrings.current.designs.fluentIcons.states.success) {
//                            FluentIcons.AnimatableIcons.AddCircleFilled(
//                                modifier = Modifier
//                                    .fillMaxSize(),
//                                state = UIKitAddCircleAnimateState.Success,
//                                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                                autoTint = autoTint.value,
//                                lineWidth = lineWidthProperty.value
//                            )
//                        },
//                    )
//                )
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                LineWidthSlider()
//
//                Spacer(Modifier.height(UIKitSpacing.basicSpacing))
//
//                UIKitSettingCard(
//                    title = LocalStrings.current.designs.fluentIcons.options.autoTint,
//                    onClick = {
//                        autoTint.value = !autoTint.value
//                    },
//                    icon = FluentIcons.PaintBrush
//                ) {
//                    UIKitToggleSwitch(
//                        checked = autoTint.value,
//                        onCheckedChange = { autoTint.value = it },
//                    )
//                }
//            }
//        }
//
//        @Composable
//        override fun IconContent(modifier: Modifier) {
//            FluentIcons.AnimatableIcons.AddCircleFilled(
//                modifier = modifier,
//                state = UIKitAddCircleAnimateState.entries[stateProperty.value],
//                primaryTint = generalOptionsStateProperty.tintColor.value.getColor(),
//                autoTint = autoTint.value,
//                lineWidth = lineWidthProperty.value
//            )
//        }
//    }
//)
//
//@Composable
//@Preview
//private fun DownloadIconExtendedOptionsPreview() {
//    makeAnimatableIconList(OptionState(Color.Unspecified.toHsv(), Color.Unspecified.toHsv()))[0].ExtendedOptions()
//}