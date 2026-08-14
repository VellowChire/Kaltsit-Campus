package com.meishu.sdk.meishu_ad.reward;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.a */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16250a extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60772a;

    public C16250a(FullScreenMediaView fullScreenMediaView) {
        this.f60772a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f60772a.f60754a.m72183b()) {
            return;
        }
        this.f60772a.start();
    }
}
