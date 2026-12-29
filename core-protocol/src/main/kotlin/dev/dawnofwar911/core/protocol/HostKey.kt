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
 * Host key handover to Enhanced Glance: an additive launcher API v1 action (no AIDL change). The
 * launcher calls IGlanceProvider.performActionWithOptions([TARGET_ID], [ACTION_SET_KEY], options)
 * with [EXTRA_HOST_KEY] (empty = clear) and [EXTRA_HOST_NAME] in the options bundle.
 */
object HostKey {
    const val TARGET_ID = "__host__"
    const val ACTION_SET_KEY = "set_host_key"
    const val EXTRA_HOST_KEY = "dev.dawnofwar911.glance.host_key"
    const val EXTRA_HOST_NAME = "dev.dawnofwar911.glance.host_name"
}
