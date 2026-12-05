package com.rdevzph.fpsmeter.model

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RendererBadgeTest {
    @Test fun badgeRequiresFpsSurfaceFlingerAndEnabledSetting() {
        assertTrue(shouldShowRendererBadge(true, FpsProvider.SURFACE_FLINGER, true))
        assertFalse(shouldShowRendererBadge(true, FpsProvider.SURFACE_FLINGER, false))
        assertFalse(shouldShowRendererBadge(false, FpsProvider.SURFACE_FLINGER, true))
        assertFalse(shouldShowRendererBadge(true, FpsProvider.CHOREOGRAPHER, true))
    }
}
