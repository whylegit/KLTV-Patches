package kltv.patches.example

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch

@Suppress("unused")
val removeAdsPatch = bytecodePatch(
    name = "Remove ads",
    description = "Disables Amazon, DoubleClick, Generic, and Sponsor ad providers in KLTV Weather."
) {
    compatibleWith("com.kltv.android.weather"())

    execute {
        adProviderActivateFingerprint.method.addInstructions(
            0,
            """
            return-void
            """
        )
    }
}
