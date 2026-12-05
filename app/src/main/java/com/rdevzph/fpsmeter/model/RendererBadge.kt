package com.rdevzph.fpsmeter.model

/** The badge is a display option; disabling it does not affect FPS measurement. */
fun shouldShowRendererBadge(showFps: Boolean, provider: FpsProvider, enabled: Boolean): Boolean =
    showFps && provider == FpsProvider.SURFACE_FLINGER && enabled
