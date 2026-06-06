/*
 * Copyright (C) 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.avatarpicker.domain

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

fun Modifier.applyReadBackOrder() =
    this.semantics { isTraversalGroup = true }

/**
 * Applies selectable semantics and behavior.
 *
 * @param isSelected Whether the item is currently selected.
 * @param interactionSource The MutableInteractionSource to be used by this modifier.
 * @param select Lambda to be invoked when the item is clicked to change selection.
 */
@Composable
fun Modifier.applySelectable(
    isSelected: Boolean,
    interactionSource: MutableInteractionSource,
    select: () -> Unit
): Modifier {
    return this.then(
        if (isSelected) {
            Modifier.semantics {
                selected = true // Corrected from isSelected = isSelected
                role = Role.Button
            }
        } else {
            Modifier
                .semantics { role = Role.Button } // Added role for consistency
                .clickable(
                    interactionSource = interactionSource,
                    indication = null, // No visual ripple effect
                    onClick = { select() }
                )
        }
    )
}



/**
 * Applies a border to the Composable when it gains focus.
 *
 * @param interactionSource The MutableInteractionSource to be used by this modifier.
 */
@Composable
fun Modifier.applyFocusable(
    interactionSource: MutableInteractionSource
): Modifier {
    val isFocused by interactionSource.collectIsFocusedAsState()

    return this.then(
        if (isFocused) {
            Modifier.border(3.dp, MaterialTheme.colorScheme.primary, CircleShape)
        } else {
            Modifier
        }
    )
}