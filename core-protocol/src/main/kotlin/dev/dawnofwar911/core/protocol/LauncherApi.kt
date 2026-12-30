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
 * Enhanced Glance launcher API (IGlanceProvider / IGlanceListener AIDL in this module): how a
 * launcher finds and binds the Enhanced Glance app's provider service.
 */
object LauncherApi {
    /**
     * The API version these AIDL files are. 2 adds IGlanceProvider.setHostSpace (code 9) and the
     * "wide" payload in getTargets (glance-wide v1, [GlanceWide]); everything in 1 is unchanged.
     */
    const val VERSION = 2

    /** The first version with setHostSpace and the "wide" payload. */
    const val VERSION_HOST_SPACE = 2

    /** Service intent action of the provider. */
    const val ACTION_GLANCE_PROVIDER = "dev.dawnofwar911.enhancedglance.action.GLANCE_PROVIDER"

    /** The release build's read permission. */
    const val PERMISSION_READ_GLANCE = "dev.dawnofwar911.enhancedglance.permission.READ_GLANCE"

    /** Service meta-data keys: API version, permission to hold, and the provider's package. */
    const val META_API_VERSION = "dev.dawnofwar911.enhancedglance.API_VERSION"
    const val META_PERMISSION = "dev.dawnofwar911.enhancedglance.PERMISSION"
    const val META_PACKAGE = "dev.dawnofwar911.enhancedglance.PACKAGE"
}
