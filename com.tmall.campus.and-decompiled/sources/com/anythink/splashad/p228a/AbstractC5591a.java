package com.anythink.splashad.p228a;

import android.content.Context;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.splashad.api.ATSplashAdExtraInfo;

/* JADX INFO: renamed from: com.anythink.splashad.a.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5591a {
    boolean mHasDismiss;

    public abstract void onAdClick(ATAdInfo aTAdInfo);

    public abstract void onAdDismiss(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo);

    public abstract void onAdShow(ATAdInfo aTAdInfo);

    public abstract void onDeeplinkCallback(ATAdInfo aTAdInfo, boolean z);

    public abstract void onDownloadConfirm(Context context, ATAdInfo aTAdInfo, ATNetworkConfirmInfo aTNetworkConfirmInfo);

    public void onCallbackAdDismiss(ATAdInfo aTAdInfo, ATSplashAdExtraInfo aTSplashAdExtraInfo) {
        if (this.mHasDismiss) {
            return;
        }
        this.mHasDismiss = true;
        onAdDismiss(aTAdInfo, aTSplashAdExtraInfo);
    }
}
