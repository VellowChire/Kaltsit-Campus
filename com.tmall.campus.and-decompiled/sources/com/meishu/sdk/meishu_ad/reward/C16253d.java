package com.meishu.sdk.meishu_ad.reward;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.d */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16253d extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60775a;

    public C16253d(FullScreenMediaView fullScreenMediaView) {
        this.f60775a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        FullScreenMediaView fullScreenMediaView = this.f60775a;
        int i = FullScreenMediaView.f60753r;
        fullScreenMediaView.m72117c();
    }
}
