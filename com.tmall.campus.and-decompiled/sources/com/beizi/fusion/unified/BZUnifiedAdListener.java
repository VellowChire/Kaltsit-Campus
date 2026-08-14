package com.beizi.fusion.unified;

import com.beizi.fusion.InterfaceC6298j3;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface BZUnifiedAdListener extends InterfaceC6298j3 {
    void onAdClick();

    void onAdFailed(int i);

    void onAdLoaded(BZUnifiedAdResponse bZUnifiedAdResponse);

    void onAdShown();
}
