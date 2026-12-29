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
 * Glass & blur settings the launcher passes to an overlay feed (Enhanced Feed) in the
 * ILauncherOverlay.windowAttached2 bundle. Overlays ignore keys they don't know.
 */
object GlassKeys {
    const val KEY_VERSION = "dev.dawnofwar911.glass.version"
    const val KEY_ENABLED = "dev.dawnofwar911.glass.enabled"
    const val KEY_STYLE = "dev.dawnofwar911.glass.style"
    const val KEY_RADIUS = "dev.dawnofwar911.glass.radius"
    const val KEY_OPACITY = "dev.dawnofwar911.glass.opacity"
    const val KEY_TINT = "dev.dawnofwar911.glass.tint"
    const val KEY_WALLPAPER_CAPTURE = "dev.dawnofwar911.glass.wallpaper_capture"

    /** The launcher's effective dark theme for the feed. */
    const val KEY_DARK = "dev.dawnofwar911.glass.dark"

    /** Value of [KEY_VERSION]. */
    const val VERSION = 1
    const val STYLE_STANDARD = "standard"
    const val STYLE_LIQUID = "liquid"
}
