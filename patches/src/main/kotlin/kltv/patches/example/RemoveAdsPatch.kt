package kltv.patches.example

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.bytecodePatch

internal val kltvCompatibility = Compatibility(
    name = "KLTV Weather",
    packageName = "com.kltv.android.weather"
)

@Suppress("unused")
val removeAdsPatch = bytecodePatch(
    name = "Remove ads",
    description = "Disables Amazon, DoubleClick, Generic, and Sponsor ad providers in KLTV Weather."
) {
    compatibleWith(kltvCompatibility)

    execute {
        adProviderActivateFingerprint.method.addInstructions(
            0,
            """
            return-void
            """
        )
    }
}
