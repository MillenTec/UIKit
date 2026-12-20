package com.millentec.compose.uikit.foundation.helper

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.millentec.compose.uikit.theme.token.UIKitShape

/**
 * 将该 [UIKitShape] 的每个角半径加上加数的每个角半径, 保留该形状的 type
 */
operator fun UIKitShape.plus(shape: UIKitShape): UIKitShape {
    return UIKitShape(
        topStart = (topStart + shape.topStart).coerceAtLeast(0.dp),
        topEnd = (topEnd + shape.topEnd).coerceAtLeast(0.dp),
        bottomStart = (bottomStart + shape.bottomStart).coerceAtLeast(0.dp),
        bottomEnd = (bottomEnd + shape.bottomEnd).coerceAtLeast(0.dp),
        type = type
    )
}

/**
 * 将该 [UIKitShape] 的每个角半径减去减数的每个角半径, 最小限制在 0.dp, 保留该形状的 type
 */
operator fun UIKitShape.minus(shape: UIKitShape): UIKitShape {
    return UIKitShape(
        topStart = (topStart - shape.topStart).coerceAtLeast(0.dp),
        topEnd = (topEnd - shape.topEnd).coerceAtLeast(0.dp),
        bottomStart = (bottomStart - shape.bottomStart).coerceAtLeast(0.dp),
        bottomEnd = (bottomEnd - shape.bottomEnd).coerceAtLeast(0.dp),
        type = type
    )
}

operator fun UIKitShape.plus(size: Dp): UIKitShape {
    return UIKitShape(
        topStart = (topStart + size).coerceAtLeast(0.dp),
        topEnd = (topEnd + size).coerceAtLeast(0.dp),
        bottomStart = (bottomStart + size).coerceAtLeast(0.dp),
        bottomEnd = (bottomEnd + size).coerceAtLeast(0.dp),
        type = type
    )
}

operator fun UIKitShape.minus(size: Dp): UIKitShape {
    return this + (-size)
}

/**
 * 返回的形状的每个角半径为输入形状中最大的角半径, 则返回的形状 **可能不是输入形状中的某一个**, 形状 type 为第一个输入形状
 */
fun maxOf(vararg items: UIKitShape): UIKitShape {
    val topStart = items.maxBy { it.topStart }.topStart
    val topEnd = items.maxBy { it.topEnd }.topEnd
    val bottomStart = items.maxBy { it.bottomStart }.bottomStart
    val bottomEnd = items.maxBy { it.bottomEnd }.bottomEnd
    return UIKitShape(
        topStart = topStart.coerceAtLeast(0.dp),
        topEnd = topEnd.coerceAtLeast(0.dp),
        bottomStart = bottomStart.coerceAtLeast(0.dp),
        bottomEnd = bottomEnd.coerceAtLeast(0.dp),
        type = items[0].type
    )
}

/**
 * 返回的形状的每个角半径为输入形状中最小的角半径, 则返回的形状 **可能不是输入形状中的某一个**, 形状 type 为第一个输入形状
 */
fun minOf(vararg items: UIKitShape): UIKitShape {
    val topStart = items.minBy { it.topStart }.topStart
    val topEnd = items.minBy { it.topEnd }.topEnd
    val bottomStart = items.minBy { it.bottomStart }.bottomStart
    val bottomEnd = items.minBy { it.bottomEnd }.bottomEnd
    return UIKitShape(
        topStart = topStart.coerceAtLeast(0.dp),
        topEnd = topEnd.coerceAtLeast(0.dp),
        bottomStart = bottomStart.coerceAtLeast(0.dp),
        bottomEnd = bottomEnd.coerceAtLeast(0.dp),
        type = items[0].type
    )
}