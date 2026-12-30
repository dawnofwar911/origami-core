/*
 * Copyright (C) 2026 dawnofwar911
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

package dev.dawnofwar911.core.protocol

/**
 * Opt-in "Use launcher's colours" contract: Origami publishes the colour scheme its own settings
 * draw with, so Enhanced Glance and Enhanced Feed can use it when the user asks for it there.
 * Every app's DEFAULT is the system's own Material You palettes, not this.
 *
 * Origami (the provider):
 * - An exported, read-only ContentProvider at [AUTHORITY] (no permission: theme colours only, no
 *   personal data). query/insert/update/delete are unsupported; it answers
 *   `ContentResolver.call(Uri.parse("content://$AUTHORITY"), METHOD_GET_SCHEME, null, null)` with a
 *   Bundle holding [KEY_VERSION] = [VERSION], [KEY_UPDATED_AT] (epoch ms the scheme last changed),
 *   [KEY_SOURCE] (one of the SOURCE_ values: which accent option produced it) and, for each of
 *   [ROLES] it sets, Int ARGB at [lightKey] and [darkKey]. A role left out means Material 3's
 *   baseline for that role.
 * - When the scheme changes (accent option, colour style, wallpaper or system palette, theme),
 *   an explicit broadcast [ACTION_COLORS_CHANGED] to each of [Packages.ENHANCED_GLANCE] and
 *   [Packages.ENHANCED_FEED] (Intent.setPackage), extra [KEY_UPDATED_AT].
 *
 * The apps (readers): offer the option only while Origami is the default home app, read the
 * scheme on start / resume / the broadcast, and fall back to System colours whenever Origami
 * isn't home, doesn't answer, or answers with another [VERSION].
 */
object LauncherColors {
    const val AUTHORITY = "dev.dawnofwar911.foldlauncher.colors"
    const val METHOD_GET_SCHEME = "getScheme"
    const val ACTION_COLORS_CHANGED = "dev.dawnofwar911.origami.action.COLORS_CHANGED"

    const val KEY_VERSION = "version"
    const val KEY_UPDATED_AT = "updatedAt"
    const val KEY_SOURCE = "source"

    /** Value of [KEY_VERSION]. */
    const val VERSION = 1

    /** [KEY_SOURCE]: the system palettes (Origami's accent option "System"). */
    const val SOURCE_SYSTEM = "system"
    const val SOURCE_WALLPAPER = "wallpaper"
    const val SOURCE_CUSTOM = "custom"

    /** Material 3 ColorScheme role names (the Compose parameter names). Only ever added to. */
    val ROLES = listOf(
        "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary",
        "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer",
        "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer",
        "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant",
        "surfaceTint", "inverseSurface", "inverseOnSurface", "outline", "outlineVariant", "scrim",
        "surfaceBright", "surfaceDim", "surfaceContainer", "surfaceContainerHigh",
        "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest",
    )

    fun lightKey(role: String) = "light.$role"
    fun darkKey(role: String) = "dark.$role"
}
