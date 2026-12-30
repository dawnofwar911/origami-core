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
 * glance-wide v1: a launcher (Origami) draws Enhanced Glance's cards full width on a wide screen
 * (an unfolded Fold's inner screen). The full contract, with examples and fixtures, is Origami's
 * docs/contracts/glance-wide-v1.md; the JSON fixtures are in this repo's fixtures/glance-wide-v1/.
 *
 * Ownership: Enhanced Glance decides WHAT (which cards, their order, the wide layout, tiles,
 * detail panels, charts). The launcher decides WHERE and HOW BIG (placement, width, height, rows,
 * folded or unfolded) and tells the app through IGlanceProvider.setHostSpace (launcher API v2).
 *
 * Three parts, all additive Bundles (unknown keys are ignored; keys are never repurposed):
 * 1. Host space, launcher -> app: setHostSpace(Bundle) with the HOST_ / SURFACE_ keys below.
 * 2. Wide payload, app -> launcher: getTargets() gains a feed-level [KEY_WIDE] Bundle (layouts per
 *    surface) and a per-target [KEY_WIDE] Bundle (detail panel, tile text, pinned flag).
 * 3. Host present, readable any time: [GlanceHost] (a provider call plus a change broadcast).
 */
object GlanceWide {
    /** Version of the wide Bundles ([KEY_VERSION] in the space and in the feed-level wide Bundle). */
    const val VERSION = 1

    /** Contract name, as [GlanceHost.KEY_CONTRACT] reports it. */
    const val CONTRACT = "glance-wide"

    /** Below this width (dp) a surface is never drawn wide. A Fold's cover is ~410 dp, its inner screen ~860 dp. */
    const val MIN_WIDTH_DP = 600f

    /** From this height (dp) the Dashboard layout has room for its row of tiles; shorter, it is drawn as Card + tiles. */
    const val DASHBOARD_MIN_HEIGHT_DP = 250f

    /** A layout made for a width further than this share from the current one is a size mismatch (logged, still drawn). */
    const val SIZE_TOLERANCE = 0.15f

    // ---------------------------------------------------------------------------------------
    // 1. Host space (setHostSpace)

    const val KEY_VERSION = "version"

    /** String: the launcher's package. */
    const val KEY_HOST = "host"

    /** boolean: the launcher draws this app's cards (its Glance provider is this app and At a Glance is on). */
    const val KEY_HOSTING = "hosting"

    /** boolean: the launcher's own wide setting is on ("Follow Enhanced Glance"). False: never draws wide; the app may skip the wide payload. */
    const val KEY_WIDE_ALLOWED = "wideAllowed"

    /** long: bumped by the launcher whenever any surface value changes. Echoed back in the feed's wide Bundle. */
    const val KEY_SPACE_GENERATION = "spaceGeneration"

    /** ArrayList<Bundle>: one Bundle per surface (screen) the launcher knows, at most [MAX_SURFACES]. */
    const val KEY_SURFACES = "surfaces"

    /** String: which screen, one of SURFACE_. */
    const val KEY_SURFACE = "surface"

    /** boolean: the surface on screen now (exactly one is active while the launcher is visible). */
    const val KEY_ACTIVE = "active"

    /** float: the Glance's drawable width / height in dp (inside its padding). */
    const val KEY_WIDTH_DP = "widthDp"
    const val KEY_HEIGHT_DP = "heightDp"

    /** int: grid rows the Glance spans (the launcher's height setting), and the grid's columns. */
    const val KEY_ROWS = "rows"
    const val KEY_COLUMNS = "columns"

    /** float: one grid cell in dp. */
    const val KEY_CELL_WIDTH_DP = "cellWidthDp"
    const val KEY_CELL_HEIGHT_DP = "cellHeightDp"

    /** int / float: the display's densityDpi and the font scale the launcher draws with. */
    const val KEY_DENSITY_DPI = "densityDpi"
    const val KEY_FONT_SCALE = "fontScale"

    /** String: one of POSTURE_. */
    const val KEY_POSTURE = "posture"

    /** int: Display id the surface was last seen on (informational). */
    const val KEY_DISPLAY_ID = "displayId"

    const val SURFACE_INNER = "inner"
    const val SURFACE_COVER = "cover"

    /** A device with one screen (a phone or tablet that doesn't fold). */
    const val SURFACE_MAIN = "main"

    const val POSTURE_FOLDED = "folded"
    const val POSTURE_UNFOLDED = "unfolded"
    const val POSTURE_UNKNOWN = "unknown"

    // ---------------------------------------------------------------------------------------
    // 2. Wide payload (getTargets)

    /** Bundle: at the feed level the layouts; on a target its detail panel and tile. */
    const val KEY_WIDE = "wide"

    /** ArrayList<Bundle>: one per surface the app wants drawn wide, at most [MAX_SURFACES]. A surface without one is drawn as today's card. */
    const val KEY_LAYOUTS = "layouts"

    /** String: one of LAYOUT_. */
    const val KEY_LAYOUT = "layout"

    /** float: the space (dp) the app built this layout for (from setHostSpace). */
    const val KEY_FOR_WIDTH_DP = "forWidthDp"
    const val KEY_FOR_HEIGHT_DP = "forHeightDp"

    /** int 0..[MAX_TILES]: how many tiles (A 0, B 3, C 4). */
    const val KEY_TILE_COUNT = "tileCount"

    /** String: one of TILES_. */
    const val KEY_TILE_MODE = "tileMode"

    /** float 0..1: the hero's share (B: of the width, default 0.6; C: of the height, default 0.625). */
    const val KEY_HERO_SHARE = "heroShare"

    /** Bundle: the most the hero's detail panel shows in this layout (ROOM_ keys, all int). */
    const val KEY_ROOM = "room"

    const val ROOM_ROWS = "rows"
    const val ROOM_STATS = "stats"
    const val ROOM_HOURS = "hours"
    const val ROOM_CHIPS = "chips"
    const val ROOM_BARS = "bars"
    const val ROOM_CHART_STATS = "chartStats"

    const val LAYOUT_CARD = "card"
    const val LAYOUT_TILES = "tiles"
    const val LAYOUT_DASHBOARD = "dashboard"

    const val TILES_NEXT = "next"
    const val TILES_PINNED = "pinned"

    /** Target wide Bundle: the detail panel (DETAIL_ keys). Absent: no panel, the card fills the hero. */
    const val KEY_DETAIL = "detail"

    /** boolean: this card's source is pinned (TILES_PINNED puts pinned cards first). */
    const val KEY_PINNED = "pinned"

    /** CharSequence: the tile's line 1 / line 2 (default: the header action's title / subtitle). */
    const val KEY_TILE_TITLE = "tileTitle"
    const val KEY_TILE_SUBTITLE = "tileSubtitle"

    /** ArrayList<String>: the target ids the tiles show while this card is in front, in order. Wins over [KEY_TILE_MODE]. */
    const val KEY_TILE_IDS = "tileIds"

    /** String: what the panel is ("agenda", "f1_standings", "timers", "tasks", "travel", "hourly"…). Informational only. */
    const val KEY_PANEL = "panel"

    // Detail panel
    /** String: one of TYPE_. An unknown type: no panel (the card fills the hero). */
    const val DETAIL_TYPE = "type"
    const val DETAIL_CAPTION = "caption"
    const val DETAIL_ROWS = "rows"
    const val DETAIL_STATS = "stats"
    const val DETAIL_CHIPS = "chips"
    const val DETAIL_BOXED = "boxed"
    const val DETAIL_HOURS = "hours"
    const val DETAIL_STEPS = "steps"
    const val DETAIL_CURRENT = "current"
    const val DETAIL_TITLE = "title"
    const val DETAIL_BODY = "body"
    const val DETAIL_CHART = "chart"

    const val TYPE_ROWS = "rows"
    const val TYPE_STATS = "stats"
    const val TYPE_HOURLY = "hourly"
    const val TYPE_STEPS = "steps"
    const val TYPE_NOTE = "note"
    const val TYPE_CHART = "chart"

    // Row (Bundle in DETAIL_ROWS)
    const val ROW_TITLE = "title"
    const val ROW_SUB = "sub"
    const val ROW_LEAD = "lead"
    const val ROW_TRAILING = "trailing"
    const val ROW_STRIPE = "stripe"
    const val ROW_ACCENT = "accent"
    const val ROW_TRAILING_ACCENT = "trailingAccent"
    const val ROW_ENDS_AT = "endsAt"
    const val ROW_FRACTION = "fraction"
    const val ROW_CHECK = "check"

    // Stat (Bundle in DETAIL_STATS)
    const val STAT_VALUE = "value"
    const val STAT_LABEL = "label"
    const val STAT_SUB = "sub"
    const val STAT_ACCENT = "accent"

    // Hour (Bundle in DETAIL_HOURS)
    const val HOUR_LABEL = "label"
    const val HOUR_ICON = "icon"
    const val HOUR_ICON_NAME = "iconName"
    const val HOUR_TEMP = "temp"
    const val HOUR_EXTRA = "extra"
    const val HOUR_NOW = "now"

    // Chart (Bundle in DETAIL_CHART)
    const val CHART_KIND = "kind"
    const val CHART_VALUES = "values"
    const val CHART_LABEL_INDICES = "labelIndices"
    const val CHART_LABEL_TEXTS = "labelTexts"
    const val CHART_HIGHLIGHT_FROM = "highlightFrom"
    const val CHART_HIGHLIGHT_TO = "highlightTo"
    const val CHART_MARKER = "marker"
    const val CHART_LOW = "low"
    const val CHART_HIGH = "high"
    const val CHART_MIN = "min"
    const val CHART_MAX = "max"

    const val CHART_LEVEL_BARS = "level_bars"
    const val CHART_BARS = "bars"
    const val CHART_SCALE = "scale"
    const val CHART_ARC = "arc"
    const val CHART_RING = "ring"

    // Limits: the launcher truncates anything over them (never drops the card for it).
    const val MAX_SURFACES = 3
    const val MAX_TILES = 4
    const val MAX_TILE_IDS = 8
    const val MAX_ROWS = 8
    const val MAX_STATS = 4
    const val MAX_CHIPS = 4
    const val MAX_HOURS = 12
    const val MAX_STEPS = 6
    const val MAX_BARS = 48
    const val MAX_LABELS = 12
    const val MAX_TEXT = 80

    /** The whole wide payload (all targets' wide Bundles plus layouts), marshalled, should stay under this. */
    const val MAX_PAYLOAD_BYTES = 64 * 1024
}
