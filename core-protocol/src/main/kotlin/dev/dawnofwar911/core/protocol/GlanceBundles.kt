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
 * Keys of the action Bundles (SmartspaceAction) the Enhanced Glance launcher API sends to
 * launchers (LAUNCHER_API.md section 4). All are additive: a launcher that ignores them still
 * renders the card correctly from `title` / `subtitle`.
 */
object GlanceBundles {
    /**
     * Header action only. While a phone or speaker timer runs: the title with the time left as
     * `%s` (a `java.util.Formatter` format with exactly one `%s` and every literal `%` doubled),
     * e.g. `"Timer · %s left"`. Sent only together with [KEY_COUNTDOWN_ENDS_AT].
     */
    const val KEY_TITLE_FORMAT = "titleFormat"

    /**
     * Header action only. `long`: epoch ms at which the countdown in [KEY_TITLE_FORMAT] reaches
     * zero. Absent when paused, ringing or not a timer.
     */
    const val KEY_COUNTDOWN_ENDS_AT = "countdownEndsAt"

    /**
     * Header action only. `ArrayList<String>`: substrings of the title, subtitle or bold support
     * to emphasise (bold or accent), e.g. the F1 card's followed drivers in its top 3 or podium
     * (`["NOR"]`). The CharSequences carry the same emphasis as bold `StyleSpan`s (sent with
     * `putCharSequence`), so a launcher may use either. Absent when there is nothing to emphasise.
     */
    const val KEY_EMPHASIS = "emphasis"
}
