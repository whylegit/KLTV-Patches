package kltv.patches.example

import app.morphe.patcher.fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal val adProviderActivateFingerprint = fingerprint {
    accessFlags(AccessFlags.FINAL)
    returns("V")
    parameters()
    custom { method, classDef ->
        classDef.type == "Lcom/wsi/android/framework/app/advertising/AdViewController\$AdProvider;" &&
                method.name == "activate"
    }
}
