package com.p1274qq.p1275e.ads.nativ;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public abstract class NativeADEventListenerWithClickInfo implements NativeADEventListener {
    @Override // com.p1274qq.p1275e.ads.nativ.NativeADEventListener
    public final void onADClicked() {
    }

    public abstract void onADClicked(View view);
}
