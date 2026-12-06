package com.millentec.compose.uikit.views.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import com.millentec.compose.uikit.foundation.isDesktopOS
import com.millentec.compose.uikit.theme.LocalStrings
import com.millentec.compose.uikit.theme.UIKitColors
import com.millentec.compose.uikit.theme.UIKitSystemColors
import com.millentec.compose.uikit.theme.token.UIKitShapes
import com.millentec.compose.uikit.theme.token.UIKitSpacing
import com.millentec.compose.uikit.theme.token.UIKitTypography
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import uikit.sharedexample.generated.resources.Res

@Composable
@Preview
fun LicensePage() {
    val strings = LocalStrings.current
    val licenseContents = remember { mutableStateOf(listOf(strings.license.loading)) }
    val density = LocalDensity.current

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            try {
                val bytes = Res.readBytes("files/LICENSE.txt")
                val string = bytes.decodeToString()
                if (string.isEmpty()) {
                    throw Exception("Read or decoded file is blank")
                }
                licenseContents.value = string.split('\n')
            } catch(e: Exception) {
                licenseContents.value = listOf(strings.license.loadingFailed(e.message ?: ""))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(UIKitSystemColors.applicationBackgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    PaddingValues(
                        UIKitSpacing.screenSideSpacing
                    ) + WindowInsets.safeDrawing.asPaddingValues(LocalDensity.current)
                )
        ) {
            Text(
                text = LocalStrings.current.license.title,
                style = UIKitTypography.largeTitle,
                color = UIKitColors.text.primary
            )

            Spacer(modifier = Modifier.height(UIKitSpacing.titleSpacing))

            Text(
                text = LocalStrings.current.license.description,
                style = UIKitTypography.body,
                color = UIKitColors.text.primary
            )

            Spacer(modifier = Modifier.height(UIKitSpacing.sectionSpacing))

            SelectionContainer {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(if (isDesktopOS()) UIKitShapes.regular else UIKitShapes.large)
                        .background(UIKitSystemColors.cardSurfaceColor)
                        .horizontalScroll(rememberScrollState()),
                    contentPadding = PaddingValues(UIKitSpacing.x2Spacing),
                ) {
                    items(licenseContents.value.size) {
                        Text(
                            text = licenseContents.value[it],
                            style = UIKitTypography.body,
                            color = UIKitColors.text.primary
                        )
                    }
                }
            }
        }
    }
}