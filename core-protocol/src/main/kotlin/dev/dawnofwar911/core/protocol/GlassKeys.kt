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

    /**
     * Glass texture v2: the grain the launcher draws over its glass, as a String:
     * [TEXTURE_NONE] (texture off), [TEXTURE_FILM] or [TEXTURE_PAPER]. Absent: the overlay's own.
     * Sent even when off, so an overlay can tell "off" from "an older launcher".
     */
    const val KEY_TEXTURE = "dev.dawnofwar911.glass.texture"

    /**
     * Glass texture v2: the grain's strength as a Float 0..1 (the alpha of the grain layer,
     * Origami's "Texture intensity" / 100). Only meaningful when [KEY_TEXTURE] is not [TEXTURE_NONE].
     */
    const val KEY_TEXTURE_INTENSITY = "dev.dawnofwar911.glass.texture_intensity"

    /** Value of [KEY_VERSION]: the newest format. Not a minimum; every key stays optional. */
    const val VERSION = 2

    /** The first [KEY_VERSION] with [KEY_TEXTURE] and [KEY_TEXTURE_INTENSITY]. */
    const val VERSION_TEXTURE = 2
    const val STYLE_STANDARD = "standard"
    const val STYLE_LIQUID = "liquid"

    const val TEXTURE_NONE = "none"

    /** Film grain: black and white grains (128 px tile, seed 20260101). */
    const val TEXTURE_FILM = "film"

    /** Origami's paper grain: warm mottling with short fibres (128 px tile, seed 20260101). */
    const val TEXTURE_PAPER = "paper"
}
