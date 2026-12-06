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
    description = "Disables all ad providers, top tab banners, and scrollable sponsored cards in KLTV Weather."
) {
    compatibleWith(kltvCompatibility)

    execute {
        // 1. Block AdViewController.AdProvider.activate()
        adProviderActivateFingerprint.method.addInstructions(
            0,
            """
            return-void
            """
        )

        // 2. Make AdProviderBuilder.build() return null for all banners & cards
        adProviderBuilderFingerprint.method.addInstructions(
            0,
            """
            const/4 v0, 0x0
            return-object v0
            """
        )

        // 3. Hide CardAd (View.GONE = 0x8) and exit pickAd() immediately
        cardAdPickAdFingerprint.method.addInstructions(
            0,
            """
            const/16 v0, 0x8
            invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V
            return-void
            """
        )
    }
}
