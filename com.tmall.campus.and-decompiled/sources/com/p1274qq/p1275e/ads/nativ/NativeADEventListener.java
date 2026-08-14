package com.p1274qq.p1275e.ads.nativ;

import com.p1274qq.p1275e.comm.util.AdError;

/* JADX INFO: loaded from: classes6.dex */
public interface NativeADEventListener {
    void onADClicked();

    void onADError(AdError adError);

    void onADExposed();

    void onADStatusChanged();
}
