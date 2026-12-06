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

internal val adProviderBuilderFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returns("Lcom/wsi/android/framework/app/advertising/AdViewController\$AdProvider;")
    custom { method, classDef ->
        classDef.type == "Lcom/wsi/android/framework/app/advertising/AdProviderBuilder;" &&
                method.name == "build"
    }
}

internal val cardAdPickAdFingerprint = fingerprint {
    accessFlags(AccessFlags.PRIVATE)
    returns("V")
    parameters()
    custom { method, classDef ->
        classDef.type == "Lcom/wsi/android/framework/app/ui/widget/cards/CardAd;" &&
                method.name == "pickAd"
    }
}
