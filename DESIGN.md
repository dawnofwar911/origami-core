# Design language: Origami, Enhanced Glance, Enhanced Feed

The one look and feel for all three apps. **Read this before you design, mock or build any UI in
Origami, Enhanced Glance (EG) or Enhanced Feed (EF).** When you find a difference between this document and the code, either fix the code or
update this document in the same PR. Don't let the two drift apart.

Written from the real code on 2 Jan 2027: Origami `main` b5f3320, EG `main` 080178b, EF `main`
eaee24b, plus Origami's settings preview audit (v3). File paths: Origami
`lawnchair/src/app/lawnchair/...`, EG `app/src/main/java/dev/dawnofwar911/enhancedglance/...`, EF
`app/src/main/java/dev/dawnofwar911/enhancedfeed/...`.

## 1. Taste (Alex's standing rules)

| Rule | What it means in practice |
|---|---|
| Quiet | Nothing shouts. No badges, banners, colour blocks or extra chrome unless a fault needs fixing. |
| One accent | The scheme's `primary` is the only accent colour. Alex's is peach (System palette from his wallpaper, about `#F4BA88` dark). Never hard-code it. |
| Grey secondary text | Summaries, hints, scope words and footnotes use `onSurfaceVariant`. Never the accent. |
| Minimal helper text | At most **one grey line** under a row. Leave it out when the title already says it. |
| No coloured tags | Scope and status go in a plain grey line ("Inner screen"), never in a tinted chip or pill. Review markers in mocks ("NEW", "CHANGED") are annotations and must never ship as UI. |
| Ticks only where the component has them | Don't add a check or tick to a button, chip, tile or row. Use only the ticks the existing components already draw (see 4.3). |
| No bounce | Springs have no overshoot. Sheets open once at full height. |
| No blank frames | Something is drawn in every frame. No two pages' text at once, no empty strip mid-swipe. |
| Match, don't invent | Reuse the component the apps already have. A new component needs Alex's OK and an entry here. |

## 2. Wording

| Rule | Good | Avoid |
|---|---|---|
| Name a switch by what it does when on | "Inner screen uses cover home" | "Same home screen on both screens" |
| Short labels (buttons ≤ 2 words, segments ≤ 16 chars) | "Copy cover home", "Start fresh" | "Copy cover home to inner screen" |
| One grey line max, plain words | "Also labels and dock" | A paragraph explaining the feature |
| Personal, not generic | "Stories you keep reading" | "Content based on user behaviour" |
| UK English | colour, customise, centre, licence (noun) | color, customize |
| Absolute dates and times | "Fri 3 Jan, 09:00", "Snow from Fri 3 am" | "in 2 days", "next week" (except live countdowns) |
| Screens | "Cover screen", "Inner screen", "Cover and inner screen" | "outer display", "main screen" |
| Make sense without Origami | EG and EF settings read correctly when another launcher is home; Origami-only rows are hidden, not left unexplained | "Requires Origami" on a row nobody can use |
| Sentence case | "Glance size" | "Glance Size" |

## 3. Colour and type tokens

All three apps default to **System**: the system tonal palettes read through the Context the UI is
drawn in, re-read on every configuration change, and mapped with Lawnchair's `toComposeColorScheme`
(origami-core README, "Colours"). Origami's own palette (`theme/color/OrigamiColorScheme.kt`: navy
`#1C2A50` accents, paper seed `#A9855A` neutrals, persimmon `#D2603A` tertiary) is its default for
fresh installs and applies only when the accent is not System. EG and EF can opt in to "Use
launcher's colours" (`LauncherColors`) while Origami is home.

| Role | Used for | Dark on Alex's phone (sampled) |
|---|---|---|
| `background` / `surface` | Page, floor (the same colour, so nothing shows behind a sliding page) | `#17120C` |
| `surfaceContainer` | Settings row cards (`PreferenceTemplate`, segmented list colours) | `#231E1B` |
| `surfaceContainerHigh` | Dialogs (`OrigamiDialogs`), Glance size cards | — |
| `surfaceContainerHighest` | Unselected segments and tiles, the per-screen pill | — |
| `primary` | The accent: section headings, selected segment, switches, primary buttons, pill, action rows | `#F4BA88` |
| `onPrimary` | Text and ticks on `primary` | — |
| `primaryContainer` / `onPrimaryContainer` | Selected tile in `OrigamiTilePicker` only | — |
| `onSurface` | Titles | — |
| `onSurfaceVariant` | Summaries, hints, icons at the start of rows, footnotes | — |
| `tertiary` | Only for peeking at the other screen's settings (pill tint, "Editing Cover screen") | — |
| `error` | Destructive action rows (`OrigamiRowDecor.Tone.DANGER`) | — |

Documented exceptions (don't copy them anywhere else): the per-screen **differs dot** (9 dp, hard-coded
persimmon `#FFB59A` dark / `#E8643C` light, `origamiDotColor()`), and the dock's drop highlight
(`dock/DockStyle.peach`, 18 % wash). See Drift.

| Type (M3 roles) | Used for |
|---|---|
| `titleMedium` | Row titles (`PreferenceTemplate`) |
| `bodyMedium` | Row summaries, the grey line, choice summaries at the end of a title |
| `titleSmall` + `primary` | Section heading above a card (`PreferenceGroup`, 48 dp tall, 32 dp inset) |
| `labelLarge` | Segment and tile labels, pills ("New stories", SemiBold) |
| Font | Origami Sans on fresh Origami installs (`FontCache.origamiText` / `origamiTextMedium`); existing installs keep theirs. EG and EF use the system font. |

## 4. Settings components

### 4.1 Page and rows

| Part | Spec | Code |
|---|---|---|
| Page | Large collapsing title; on an expanded screen (≥ 840 × 480 dp) the home list stays on the left at 420 dp with the open category highlighted | Origami `PreferenceScaffold`, EG/EF same pattern (EF `docs/SETTINGS.md`) |
| Card | Rows joined into one rounded card with M3's segmented gap, `surfaceContainer` | `PreferenceGroup` / `PreferenceTemplate` (all three) |
| Heading | Optional, `titleSmall` in `primary`, above the card; optional grey description below it | `PreferenceGroup(heading = …)` |
| Row | 24 dp outlined start icon in `onSurfaceVariant` (text at 56 dp); title; one grey summary line; end: chevron/nothing (page), switch, or value | `PreferenceTemplate`, `ClickablePreference`, `SwitchPreference` |
| Category row (home) | 24 dp icon in a 32 dp box, title, summary of current values | `PreferenceCategory` |
| Switch | M3 `Switch`; thumb shows **check when on, close when off** (the switch's own icons) | Origami `SwitchPreference`, EG `SettingsComponents.kt`, EF `PreferenceComponents.kt` |
| Action row | Title in `primary` (e.g. "Create backup"); destructive ones in `error` | `OrigamiRowDecor.Tone` |
| List choice | Bottom sheet of radio rows. 2–3 short choices become segmented buttons instead | `ListPreference`, `fitsSegmented()` |
| Radio page | A page of radio rows with an optional grey description | `OrigamiRadioRow`, EF `RadioPreference` |
| Row that doesn't apply | **Hidden, not greyed out.** It slides away (expand/shrink + fade) while it doesn't apply, keeps its stored value, and comes back when it applies again. See 4.7 | Origami `ExpandAndShrink(visible = …)`; EG/EF `AnimatedVisibility` |
| Screen hint | A grey line "Inner screen" / "Cover screen" on a setting that only applies to one screen, shown while you're editing the other. It stays visible and editable | `ScreenOnlyGate`, `OrigamiRowDecor.screenHint` |
| Per-screen pill | Cover/Inner pill in the top bar while separate settings are on; long-press opens the sheet | `PerScreenPill` |
| Differs dot | 9 dp dot after the title when the other screen has a different value; tap for the tooltip (Match, Compare all) | `OrigamiDifferDot` |

### 4.2 Choices

| Control | When | Look |
|---|---|---|
| **Segmented buttons** | 2–3 short choices (≤ 16 chars each) on one row | Label, then buttons under it, 40 dp, full width. One style in all three apps: `OrigamiSegmentedRow` (connected, filled `primary` selected, with the check; D1/D2). See 4.3 on ticks. |
| **Tile picker** | A visual preset that's hard to describe in words (Folders › Style) | 90 dp tiles, 14 dp corners, 48 dp picture; selected = `primaryContainer`, SemiBold label; **no tick** (`OrigamiTilePicker`) |
| **Swatch row** | Accent colour | 46 dp circles, selected one has a 2.5 dp `primary` ring and a tick (`OrigamiSwatchRow`) |
| **Chips** | Sets you add to or remove from (topics, muted words, leagues) | M3 `InputChip` / `SuggestionChip` / `FilterChip` with no leading tick. Not for single choices (use segmented buttons) |
| **Slider** | Continuous values | `SliderPreference` with haptics; screen hint above the track |

### 4.3 Ticks (the rule that started this doc)

Ticks appear **only** where the component draws one itself today:

| Component | Tick |
|---|---|
| Switch thumb | check on / close off (all three apps) |
| Segmented buttons | selected segment shows a check: Origami `OrigamiSegmentedRow` draws `Icons.Filled.Check` 18 dp + 6 dp gap; M3 `SegmentedButton` (Origami Updates, EG, EF) shows its default selected icon, which is a check |
| Swatch | check on the selected colour |
| Dialog checkbox | `MaterialCheckBox`, `primary` box, `onPrimary` tick |
| Football team picker | check on a team you follow (EG/EF) |

Don't add a tick to any other button, tile, chip, card or row. A mock that shows one anywhere else is wrong.

### 4.3a Segmented labels never truncate (Alex, 2 Jan 2027 07:49)

- A segmented button label must **never** ellipsise or clip ("Autom…", "Always sh…" is a bug).
- Write short labels: aim for about 10 characters or fewer, in every language.
- If any label would still ellipsise at the current width and font scale (cover screen, large text), the component **falls back to a list-choice row**: title plus the current value as its grey line, tapping opens a choice sheet/radio page. The fallback is decided by measuring, not by screen name.
- The grey helper line under a segmented row must not repeat the selected label; it says something the buttons don't.
- Components: EF `SegmentedPreference` (fallback being added), Origami `OrigamiSegmentedRow` (has it since Origami #136: measures each label with `labelLarge` at the row's width, room for the check on every button, and falls back to the `ListPreference` radio sheet; cover labels shortened: Dock Trigger Left/Right, Auto-hide Off, Search bar width Icons, time format System/12-hour/24-hour, Force screen profile Auto), EG segmented rows follow the same rule.

### 4.4 Buttons and confirm flows

| Case | Spec |
|---|---|
| Change that moves things (Glance size) | Nothing saves until **Apply**. Then **Cancel** (`TextButton`) + **Apply** (filled `Button`), end-aligned under the control. Back or leaving the page cancels |
| After a change that moved items | A home-screen snackbar with **Undo**. In Settings there's also an "Undo last …" row in its own card, shown only while there's something to undo (`GlanceResizeUndoGroup`) |
| Dialog buttons | Text buttons in the accent, 12 % accent ripple (`OrigamiDialogs.styleButton`) |
| Primary action on a Glance card | Filled pill in the wallpaper accent, no text shadow (ringing timer's **Stop**); others tonal (2-row) or outlined (1-row) (`GlanceButtonStyle`) |
| Button inside a row | `FilledTonalButton` at the row end (EF Health fix, EG "Change in Origami"). Not outlined |
| Confirm pair (sheet or dialog) | `TextButton` Cancel + filled confirm, all three apps. Not outlined |

### 4.5 Dialogs and sheets

- **Dialogs Origami opens from home** (folder Add apps/colour, Glance confirms, Pause app, update
  prompts) use `OrigamiDialogs.builder()`: the Settings palette, Material 3 non-dynamic theme,
  `surfaceContainerHigh`, 28 dp corners, `onSurface` title, `onSurfaceVariant` message, accent
  buttons and checkboxes (#125). Never use the platform or dynamic-colour default. System dialogs
  (app info, uninstall, widget bind) are left alone.
- **Home sheets** (customise app/folder, resize, gesture warnings) use `ComposeBottomSheet` with
  `LawnchairTheme(origami = true)`.
- **Bottom sheets** open once at full height (`skipPartiallyExpanded = true`) with no spring
  overshoot. This covers the Updates / What's new sheets (Origami #124, EG #59, EF #53). Load the
  content first (a spinner on the row, 3 s timeout), then open the sheet.

### 4.6 Previews (from the settings audit, v3)

- **At most one inline preview per screen.** A picker sheet counts as its own screen.
- Use a preview only for a visual choice that's hard to picture from words (columns, row height,
  dock style, folder style). Switches and text choices get no preview.
- The preview shows the real thing (live view on the wallpaper), pinned at the top and following the
  screen being edited. No abstract drawings, and no Now/After pairs that pop in mid-page.
- **Reference:** Home screen › Dock › Dock style (`HomeDockStylePickerRow`: one picture per style in
  the sheet, on the real wallpaper).

### 4.7 Rows that don't apply (hide, don't grey out)

A setting that doesn't apply in the current state is **hidden**, not shown disabled. Rule (Alex, 2 Jan 2027):

**Hide or explain? It depends on where the blocker is** (Alex, 2 Jan 2027 07:46):

| Blocker | Do | Example |
|---|---|---|
| Another setting on the **same screen** (the user can see why) | **Hide** the row (below), value kept, out of search | Dock › Strip height/width while the dock is on a left/right edge; Date › Calendar while Show date is off |
| Something the user **can't see on that screen**: a missing permission, an app not installed, an account or connection not set up | **Keep the row visible** with one short grey reason and a tap to fix | "Needs Calendar access · Allow"; "Needs Enhanced Feed · Get it"; "Connect Home Assistant · Set up" |

A greyed-out row with no explanation is never allowed. The reason line is the row's one grey line (one grey line max, section 2); the fix is a tap on the row or its tonal button (4.4).

For the same-screen case:

- Wrap the row in the existing animated-visibility pattern, don't invent a new one:
  Origami `ExpandAndShrink(visible = condition) { OrigamiAnchor(…) { … } }`
  (`components/layout/ExpandAndShrink.kt`: `AnimatedVisibility` with `expandVertically() + fadeIn()` /
  `shrinkVertically() + fadeOut()`), as Glass › Texture style/intensity, Home labels size, Tilt and
  Folders already do. EG/EF: `AnimatedVisibility` with the same enter/exit.
- The stored value is never changed or reset when the row hides. It reappears with that value when
  it applies again.
- Don't leave a greyed row with an "only works when…" line instead. If the reason isn't obvious, the
  row that controls it (the switch or choice above) may carry one grey line.
- Settings search must not offer a hidden row: Origami gives its index entry the matching
  `OrigamiRowCondition` (`shownWhen = …`), e.g. `DOCK_BOTTOM` for Dock › Strip height/width.
- **Exception: screen-only settings.** A setting that only applies to one screen keeps the grey
  "Inner screen" / "Cover screen" hint and stays visible and editable while you edit the other screen
  (`ScreenOnlyGate`, 4.1). Don't hide those, on a foldable.
- **A device that doesn't fold is one screen: hide every fold option** (Alex, 2 Jan 2027). It is a
  same-device blocker, so the rows hide (never grey, no reason line), their values are kept and
  search leaves them out: the per-screen switches and caption, rows that only mean something on a
  folding phone (unfold motion, fold-aware panes, the cover's compact rows, inner screen widths and
  dock styles, Force screen profile), and screen-only rows for the other size of screen. No row
  carries an "Inner screen" / "Cover screen" hint there, and no heading is left over an empty
  group. Origami asks one check for this (`FoldDevice.isFoldable`; a fold-only row is
  `OrigamiAnchor(foldOnly = true)`), and Developer options › Act as a phone that doesn't fold shows
  it on a foldable. Words for the fold options, where a heading is needed: **Foldable screens**
  (not "Both screens"), so it is clear they are for folding phones. EG and EF have no fold options
  of their own; they follow the launcher.
- Not covered (these may stay disabled): a guard that stops you turning off the last one of a set
  (Glance date/time), a limit reached (football teams full), a button that is busy or already done
  (backup running, permission already allowed), and fields that aren't valid yet (Save).

- Put a row that hides **under** the switch or choice that controls it, so turning that switch
  doesn't move it out from under your finger (Origami #136 moved Dock › Over the keyboard under
  Hide over the keyboard, and Add new apps to Home under Lock layout). When every row of a group
  hides, hide the group with its heading.

Fixes under this rule: Origami #138 (a phone that doesn't fold hides every fold option), Origami #135 (Dock › Strip height/width hide for a left/right edge handle),
Origami #136 (drift D12).

## 5. Home surfaces

### 5.1 Glass

| Rule | Detail |
|---|---|
| One source | Glass comes from the launcher's settings. Origami resolves it per surface with `BlurDrawableToken` → `GlassDrawable` (same shape, colour, opacity; opaque colours capped at the max opacity) |
| Feed follows the launcher | EF draws glass and grain **only** from the `dev.dawnofwar911.glass.*` keys Origami sends (origami-core `GlassKeys` v2): `enabled`, `style` (`standard`/`liquid`), `radius`, `opacity`, `tint`, `wallpaper_capture`, `dark`, `texture` (`none`/`film`/`paper`, 128 px tile, seed 20260101), `texture_intensity` 0..1. Every key is optional. EF's own values apply only when the key is absent |
| Opacity wording | "opacity" (higher = more opaque), never "transparency" |

### 5.2 At a Glance cards

| Style | Spec |
|---|---|
| 1-row card | Title 18 sp, shrinks one step to 16 sp before "…"; the subtitle is fitted from parts and never cut mid-word (`GlanceSubtitle`) |
| Bold 2-row block | Eyebrow 14 sp (16 sp icon), headline 40 sp (30 sp on two lines, auto-sizes down to 24 sp), support 16 sp; 64 dp visual with 16 dp corners; buttons 34 dp pills, 14 sp, 8 dp gap; progress track 10 dp (`fold_glance_bold_dimens.xml`) |
| Plate | Optional soft feathered plate, 28 dp corners, 20/16 dp padding, no stroke. With **Frosted glass** on, the same frosted home-backdrop glass as the wide layouts (`GlanceBoldView.plateDrawable`) |
| Wide (inner screen, Glance ≥ 600 dp) | The card in front at hero size plus Origami-drawn detail panels and tiles on Origami's glass. One plate behind everything. Tiles follow the screen's Frosted glass setting. EG decides **what** to show, Origami decides **where and how big** (glance-wide v1) |
| Pips / page dots | Inside the plate's bottom-left when a plate is on (`BcSmartspaceCard.setTallBottomInset`) |
| Timer buttons | Role icons before the label (stop, pause, play, close, replay, restart_alt, more_time); only the primary button is filled (EG #56–#57, Origami #121) |

### 5.3 Feed (EF)

Card overflow (⋮) menus use M3 `DropdownMenuItem` with a leading icon (Follow/Unfollow, Mute/Unmute).
"Why this story?" gives the strongest reason in plain words and leads to Your interests. The **New stories** pill is `primary`
with an arrow-up icon and a `labelLarge` SemiBold label (EF #58 `NewStoriesPill`). Text drawn straight on the
see-through backdrop (not on a card) gets a soft shadow.

## 6. Motion

| Rule | Detail |
|---|---|
| Settings pages | Shared axis X (30 dp slide, fade-through 105 ms out / 195 ms in, 300 ms). Two pages' text is never on screen together; backgrounds never slide. EG/EF: shared `SettingsFrames` + `SettingsBackProgress`; Origami: `materialSharedAxisX*` in `PreferenceNavigation` |
| Predictive back | Page scales towards 90 %, corners to 28 dp, moves 24 dp; commit is one 300 ms timeline |
| Glance pager | **Slide, don't fade.** Cards move with the finger; panels and tiles slide by the same fraction; nothing fades, so no frame is blank. When shapes differ, the swap happens at halfway, still sliding (`GlancePagerMotion`, #130/#131) |
| No bounce | No spring overshoot anywhere (sheets, pill, dock handle) |
| Fold motion | Unfold paper-crease about 350 ms; folders open like a sheet; never touch a view's alpha or visibility; everything is restored on end, cancel or a 1.2 s timeout (`docs/FOLD_MOTION.md`) |
| Honour system scale | Animator scale 0 turns motion off |
| Haptics | `TAP_LOW_EMPHASIS` (Origami MSDL) / `rememberFeedHaptics().tap()` when a choice changes, not when you re-tap the same one |

## 7. Drift found (2 Jan 2027)

| # | Where | What differs | Suggested fix |
|---|---|---|---|
| D1 | Segmented buttons | ~~Two looks: Origami `OrigamiSegmentedRow` (connected, filled) vs classic outlined M3 `SegmentedButton` in Origami Updates › Update channel, EG and EF `SegmentedPreference`~~ **Resolved (Alex, 2 Jan 2027 07:15): one style in all three apps, Origami's filled connected look (`OrigamiSegmentedRow`: M3 expressive connected `ToggleButton`, filled `primary` selected, `surfaceContainerHighest` unselected, 18 dp check kept per D2)** | EG/EF are switching `SegmentedPreference` over (their projects). Origami Updates › Update channel moved to `OrigamiSegmentedRow` (Origami #136, 2 Jan 2027) |
| D2 | Check ticks | ~~Both segmented styles show a check on the selected segment~~ **Resolved (Alex, 2 Jan 2027 06:39): keep the tick on the selected segment in all three apps. It is the standard** (4.3) | None. Don't remove it |
| D3 | Glance & Feed › Size and position | Height/Width use `FilterChip`s (`OrigamiGlanceUnified.Chips`) for a single choice | Segmented buttons (v3 audit, change A3) |
| D4 | Same page | Now/After preview pair pops in mid-page (two previews) | One live preview pinned at the top (v3 A1) |
| D5 | Secondary row buttons | ~~Mixed: EG "Change in Origami" `OutlinedButton`, EG/EF Updates sheet Cancel `OutlinedButton`~~ **Resolved (2 Jan 2027): EG/EF now follow 4.4**: a confirm pair is a `TextButton` Cancel + filled confirm; a button inside a row is tonal (`FilledTonalButton`) | None; new buttons follow 4.4 |
| D6 | Hard-coded colours | `DockStyle.peach` rgb(255,196,166)/(176,92,56) and `origamiDotColor()` `#FFB59A`/`#E8643C` ignore the scheme; on a non-peach accent they clash | Derive from `primary` (dock) and decide whether the dot should be `primary` or stay persimmon |
| D7 | Second hue | Per-screen peek uses `tertiary` for the pill and the "Editing Cover screen" subtitle | Intentional (peek must look different); keep it to peek only |
| D8 | EF "New" badge | `NewBadge` on suggested topics is a `primaryContainer` tag (`YourFeedSettings.kt`) | Against "no coloured tags": make it a grey line or drop it (EF project) |
| D9 | Settings motion code | Same spec, but two implementations: EG/EF `SettingsFrames` (frame-tested) vs Origami's soup `materialSharedAxisX` (fades may overlap) | Check Origami frame by frame; port `SettingsFrames` if text overlaps |
| D10 | Fonts | Origami Sans on fresh Origami installs; EG/EF use the system font | Leave for now; decide if EG/EF should follow Origami's font when using the launcher's colours |
| D11 | Tile vs segment selection | Tile selected = `primaryContainer`, segment selected = `primary` | Acceptable (tiles are big); don't add a third style |
| D12 | Greyed instead of hidden (Origami) | ~~Still disabled while they don't apply: Dock › Hide over the keyboard mode; Home › Add new apps to Home while the layout is locked; Glance & Feed › Background plate on a 1-row Glance; Feed switch when no feed app is installed; Developer › Force screen profile~~ **Resolved (Origami #136, 2 Jan 2027)** by the 4.7 table. Same-screen blockers hide (`ExpandAndShrink` + `OrigamiRowCondition`): keyboard mode (`DOCK_HIDE_KEYBOARD`, moved under Hide over the keyboard), Add new apps (`HOME_UNLOCKED`, moved under Lock layout), the plate's Look group on a 1-row Glance. Off-screen blockers stay with a reason and a fix: Show feed "Needs Enhanced Feed · Get it" (opens the download, "Open it" when installed), Force screen profile "Needs separate settings for each screen · Turn off Same settings on both screens" (tap goes to the Settings home) | None |
| D13 | Greyed instead of hidden (EG) | House › Find with (Cast, Home Assistant) and Leave out when Include is off (`SettingsPages` `enabled = include`); Date › Calendar when Show date is off (`SettingsPages` `enabled = showDate`); Weather warnings › Met Office region for MeteoAlarm, and MeteoAlarm country/area for Met Office (`SettingsWeatherExtras`, commented "shown always"); Energy cheap/peak thresholds with no supplier (`SettingsEnergy` `enabled = supplier != null`); Devices › Low battery level when the nudge is off (`SettingsCommuteDevices` `enabled = nudge`) | `AnimatedVisibility` per 4.7 (EG project) |
| D14 | Glance & Feed (Origami) | ~~Two Glance previews: the hub's `SmartspacePreview` "Preview" card (v3 audit row 1, kept) and the live preview on Size and position~~ **Resolved: removed (Alex, 2 Jan 2027 12:12; Origami #142)**. The hub has no preview; the only Glance preview is the live one on Size and position (4.6). The Glance widget's own settings page (opened from the home screen) keeps `SmartspacePreview` | None |

## 8. Before you build UI (checklist)

1. Read this file, then find the existing component for the job (section 4). Reuse it. Don't restyle it locally.
2. Colours come from the scheme roles in section 3. No hex values in UI code (the exceptions are listed).
3. Only one accent. Grey for everything secondary. No tinted tags or pills for scope or status.
4. No tick unless the component already draws one (4.3).
5. A row blocked by another setting on the same screen is hidden with `ExpandAndShrink` / `AnimatedVisibility`, not greyed out; a row blocked by something off-screen (permission, missing app, account) stays visible with a short reason and a tap to fix. Never grey with no explanation; keep its stored value and hide it from search. Screen-only settings are the exception: grey "Inner screen"/"Cover screen" hint, still editable, on a foldable; on a device that doesn't fold every fold option hides (4.7).
6. Segmented labels never truncate: short labels, and fall back to a list-choice row when they'd ellipsise; no grey line repeating the selected label (4.3a).
7. At most one grey line per row. Switch titles say what "on" does. UK English. Absolute dates.
8. At most one preview per screen, and only for a visual choice (4.6).
9. Anything that moves items gets Apply/Cancel first and Undo after.
10. Sheets open once at full height, with no bounce and no blank frames. The Glance pager slides.
11. EG/EF: the screen must make sense with another launcher as home. Glass only comes from `GlassKeys`.
12. Mocks: draw only the real components. Review markers go outside the phone frame and never ship.
13. New component or rule? Add it to this file in the same PR, or in an origami-core PR that the app PR links.
14. Tests for the change follow [TESTING.md](TESTING.md): extend the class's existing test file, add table rows rather than new tests, and add a screenshot golden only if it shows something no other golden does.

## 9. Keeping it current

- The canonical copy is `DESIGN.md` in **dawnofwar911/origami-core** (`main`). Each app keeps a
  short `docs/DESIGN.md` that points here and doesn't copy it.
- Changing a rule: open a PR here, list the apps it affects, and link the app PRs that follow it.
- This file is documentation, not wire contract. Changing it doesn't need a core tag or a pin bump.
