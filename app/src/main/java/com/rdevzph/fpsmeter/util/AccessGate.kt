package com.rdevzph.fpsmeter.util

import android.content.Context
import java.io.File

/** A first-use convenience gate, not protection against a determined attacker. */
object AccessGate {
    private fun marker(context: Context) = File(context.noBackupFilesDir, "first_unlock")
    fun isUnlocked(context: Context): Boolean = marker(context).exists()
    fun unlock(context: Context) { marker(context).writeText("unlocked") }
}
