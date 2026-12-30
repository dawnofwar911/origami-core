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
 * Signing certificate SHA-256 fingerprints ("AB:CD:…", upper case) each app pins for the others.
 * Check with PackageManager.hasSigningCertificate(pkg, bytes, CERT_INPUT_SHA256), which honours the
 * APK v3 rotation lineage: a rotated build matches both its current and its legacy pin.
 *
 * Whether a LEGACY or RELEASE1 (retired, publicly exposed key) pin is still accepted is each app's
 * own policy, not part of this file. Note that hasSigningCertificate also matches a retired pin on a
 * build signed by the current key, so a check for "current OR retired" passes both old and new
 * installs; a check for the current pin alone fails on installs that have not updated yet.
 */
object SigningPins {
    /**
     * Origami's release key (origami-release-2, v3 signer since Dec 2026; kept only in CI secrets).
     * Its lineage is fold-ci -> origami-release (71:16:A6:5A…0F:FF, retired) -> origami-release-2.
     */
    const val ORIGAMI_CERT_SHA256 =
        "56:D4:D1:B3:33:6F:2C:F5:DB:43:7A:ED:DD:35:6D:E0:35:F0:2C:1C:1C:27:84:A7:4E:EF:6F:37:85:0E:B4:97"

    /** Origami's retired public CI key (fold-ci.p12), first entry of its rotation lineage. */
    const val ORIGAMI_LEGACY_CERT_SHA256 =
        "C7:77:03:D6:AC:E6:DE:1F:3A:4D:9F:18:7D:47:64:98:70:20:54:F7:AC:03:49:F4:EB:3D:E2:6B:D9:EA:DB:2E"

    /**
     * Enhanced Feed's release key (feed-release-2, CN=Enhanced Feed; v3 signer since 30 Dec 2026, kept
     * only in CI secrets). Its lineage is ci -> feed-release -> feed-release-2.
     */
    const val ENHANCED_FEED_CERT_SHA256 =
        "E0:F1:B0:4F:5B:C5:EA:D9:39:4D:67:96:3C:63:42:D5:AB:1D:B2:8D:00:21:74:A6:A2:92:E1:BA:77:51:34:C7"

    /**
     * Enhanced Feed's retired release key (feed-release.p12), second entry of its rotation lineage.
     * Its private key was exposed in the public repo's history, so trust it only to recognise
     * installs that have not updated to a feed-release-2 build yet.
     */
    const val ENHANCED_FEED_RELEASE1_CERT_SHA256 =
        "51:D5:68:8B:77:5C:21:3A:6A:B4:F8:75:9C:80:15:FF:06:1B:33:5D:0A:40:2D:0E:F3:9A:F7:4C:33:70:A1:8C"

    /** Enhanced Feed's retired public CI key (signing/ci.p12, CN=Enhanced Feed CI). */
    const val ENHANCED_FEED_LEGACY_CERT_SHA256 =
        "53:43:1B:B1:CE:AC:F6:F2:89:47:B0:36:D0:DE:CF:AD:95:F7:4D:CD:8F:8D:8E:DD:9E:90:83:E9:EA:3B:99:25"

    /**
     * Enhanced Glance's release key (glance-release-2, CN=Enhanced Glance; v3 signer since 30 Dec 2026,
     * kept only in CI secrets). Its lineage is ci -> glance-release -> glance-release-2.
     */
    const val ENHANCED_GLANCE_CERT_SHA256 =
        "1D:3E:E5:87:84:24:F6:C7:D0:FD:72:92:B7:DA:20:A0:54:E0:F9:4E:9B:7E:28:EF:9C:71:80:5F:CE:38:DA:40"

    /**
     * Enhanced Glance's retired release key (glance-release.p12), second entry of its rotation lineage.
     * Its private key was exposed in the public repo's history, so trust it only to recognise
     * installs that have not updated to a glance-release-2 build yet.
     */
    const val ENHANCED_GLANCE_RELEASE1_CERT_SHA256 =
        "08:48:D5:3C:24:2E:5F:F2:39:A2:8B:88:1A:CD:24:51:C3:90:67:E4:CA:69:4B:B8:7C:FA:41:A2:82:C0:16:D7"

    /** Enhanced Glance's retired public CI key (signing/ci.p12, CN=Enhanced Glance CI). */
    const val ENHANCED_GLANCE_LEGACY_CERT_SHA256 =
        "A5:F4:3E:A9:CA:9C:32:41:7D:21:66:31:B3:3F:B3:A8:05:EC:F5:2F:2B:55:F4:97:E9:7F:70:DD:2A:DA:A1:44"
}
