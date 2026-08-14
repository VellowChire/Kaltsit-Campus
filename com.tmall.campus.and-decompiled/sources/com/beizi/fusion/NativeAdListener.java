package com.beizi.fusion;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface NativeAdListener extends InterfaceC6298j3 {
    void onAdClick();

    void onAdClosed();

    void onAdClosed(View view);

    void onAdFailed(int i);

    void onAdLoaded(View view);

    void onAdShown();
}
