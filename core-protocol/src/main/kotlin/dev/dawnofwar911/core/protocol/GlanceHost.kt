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
 * glance-wide v1, part 3: "hosted by Origami", readable at any time (Enhanced Glance's settings
 * run while Origami isn't bound). Origami docs/contracts/glance-wide-v1.md section 3.
 *
 * Origami (the provider):
 * - An exported, read-only ContentProvider at [AUTHORITY] (no permission: no personal data, only
 *   whether Origami draws Enhanced Glance's cards and the size it draws them at).
 *   `ContentResolver.call(Uri.parse("content://$AUTHORITY"), METHOD_GET_HOST, null, null)` returns
 *   a Bundle: [KEY_VERSION] = [VERSION], [KEY_CONTRACT] = [GlanceWide.CONTRACT],
 *   [KEY_CONTRACT_VERSION] = [GlanceWide.VERSION], [KEY_HOSTING], [KEY_WIDE_ALLOWED],
 *   [KEY_UPDATED_AT] and [GlanceWide.KEY_SURFACES] (the last space it sent, same Bundles).
 * - On a change of any of those an explicit broadcast [ACTION_HOST_CHANGED] to
 *   [Packages.ENHANCED_GLANCE] (Intent.setPackage), extra [KEY_UPDATED_AT].
 *
 * Enhanced Glance (the reader) treats itself as hosted while Origami is the default home app AND
 * getHost answers [KEY_HOSTING] = true; then it hides its widget-only size options (the list is
 * in the contract doc, section 3.3). No answer, another [VERSION], or Origami not home: not hosted.
 */
object GlanceHost {
    const val AUTHORITY = "dev.dawnofwar911.foldlauncher.glancehost"
    const val METHOD_GET_HOST = "getHost"
    const val ACTION_HOST_CHANGED = "dev.dawnofwar911.origami.action.GLANCE_HOST_CHANGED"

    /** Value of [KEY_VERSION]. */
    const val VERSION = 1

    const val KEY_VERSION = "version"
    const val KEY_CONTRACT = "contract"
    const val KEY_CONTRACT_VERSION = "contractVersion"
    const val KEY_HOSTING = "hosting"
    const val KEY_WIDE_ALLOWED = "wideAllowed"
    const val KEY_UPDATED_AT = "updatedAt"
}
