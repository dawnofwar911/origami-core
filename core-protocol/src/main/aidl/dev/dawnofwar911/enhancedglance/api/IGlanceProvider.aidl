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

package dev.dawnofwar911.enhancedglance.api;

import android.os.Bundle;
import dev.dawnofwar911.enhancedglance.api.IGlanceListener;

/**
 * Enhanced Glance launcher API, version 2 (v1 final + setHostSpace). See docs/LAUNCHER_API.md
 * and, for method 9, Origami's docs/contracts/glance-wide-v1.md.
 *
 * Copy this file and IGlanceListener.aidl into the launcher unchanged (same package): the
 * interface descriptor and the transaction codes below are the contract. Methods are only ever
 * added at the end with a new code; existing codes never change meaning.
 */
interface IGlanceProvider {
    /** The API version this app speaks (2 for this file; 1 = everything up to method 8). */
    int getVersion() = 1;

    /**
     * The ranked cards, front card first: a Bundle with "version" (int), "generation" (long) and
     * "targets" (ArrayList<Bundle>, see the schema in docs/LAUNCHER_API.md).
     */
    Bundle getTargets() = 2;

    /** Called with the new generation whenever the cards change; call getTargets() then. */
    void registerListener(IGlanceListener listener) = 3;

    void unregisterListener(IGlanceListener listener) = 4;

    /**
     * Runs a card's tap, action or button in this app. actionId is "header", "base", an action's
     * own "id", or a button's own "id" (v1 final; the legacy "button:<n>" still works). A button
     * is pressed without asking: call this for a confirm button only after the user confirmed.
     * Returns false if the card or action is gone. Activity starts from here need the launcher to
     * be visible and bound with BIND_ALLOW_ACTIVITY_STARTS on Android 14+; see section 5.
     */
    boolean performAction(String targetId, String actionId) = 5;

    /** Asks for a fresh render from caches (the launcher came into view, the screen turned on). */
    void requestUpdate() = 6;

    /**
     * v1 final. performAction with the launcher's own ActivityOptions bundle (launch animation,
     * display); this app adds its background-activity-start opt-in on top. Null options behave
     * exactly as performAction.
     */
    boolean performActionWithOptions(String targetId, String actionId, in Bundle activityOptions) = 7;

    /**
     * v1 final. The PendingIntent for a tap, action or button (same actionIds as performAction),
     * for the launcher to send itself while in front: a Bundle with "pendingIntent" and "kind"
     * ("activity" for a tap, "button" for a button, which asks first when the button wants a
     * confirmation), or null when the card or action is gone or has nothing to send.
     */
    Bundle getActionIntent(String targetId, String actionId) = 8;

    /**
     * v2 (glance-wide v1). The launcher tells the app the space it draws the cards in: a Bundle
     * with "version" (1), "host" (the launcher's package), "hosting" (true while the launcher draws
     * this app's cards), "wideAllowed", "spaceGeneration" (long, bumped on every change) and
     * "surfaces" (ArrayList<Bundle>, one per screen: size in dp, rows, columns, density, font
     * scale, posture, which one is active). Sent after registerListener, before getTargets, and
     * again (debounced) whenever the space changes: fold / unfold, resize, the launcher's own
     * height setting. The app answers through the normal getTargets / onTargetsChanged cycle with
     * a "wide" payload sized for that space. Only call it when getVersion() >= 2: an older binder
     * doesn't know code 9. Keys: origami-core GlanceWide.
     */
    void setHostSpace(in Bundle space) = 9;
}
