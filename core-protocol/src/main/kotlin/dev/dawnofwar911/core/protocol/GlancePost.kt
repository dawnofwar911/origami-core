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
 * The open At a Glance cards broadcast (GLANCE_POST / GLANCE_REMOVE). Received only by Enhanced
 * Glance (Origami no longer receives or relays it): senders hold the POST_GLANCE permission, are a
 * trusted package, or carry Enhanced Glance's own key. These are the legacy action names, which
 * Enhanced Glance still accepts alongside its own.
 */
object GlancePost {
    const val ACTION_POST = "dev.dawnofwar911.foldlauncher.action.GLANCE_POST"
    const val ACTION_REMOVE = "dev.dawnofwar911.foldlauncher.action.GLANCE_REMOVE"
    const val PERMISSION_SUFFIX = ".permission.POST_GLANCE"
}
