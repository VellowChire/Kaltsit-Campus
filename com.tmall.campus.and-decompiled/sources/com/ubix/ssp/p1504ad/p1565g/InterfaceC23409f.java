package com.ubix.ssp.p1504ad.p1565g;

import android.view.View;
import com.ubix.ssp.open.AdError;

/* JADX INFO: renamed from: com.ubix.ssp.ad.g.f */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC23409f {
    void onAdClicked(View view);

    void onAdClosed();

    void onAdExposeFailed(AdError adError);

    void onAdExposed();

    void onAdLoadFailed(AdError adError);

    void onAdLoadSucceed();

    void onAdSkipped();
}
