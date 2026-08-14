package com.meishu.sdk.meishu_ad.reward;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.e */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16254e extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60776a;

    public C16254e(FullScreenMediaView fullScreenMediaView) {
        this.f60776a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        FullScreenMediaView fullScreenMediaView = this.f60776a;
        int i = FullScreenMediaView.f60753r;
        fullScreenMediaView.m72116b();
    }
}
