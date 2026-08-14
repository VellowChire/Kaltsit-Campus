package com.meishu.sdk.meishu_ad.nativ;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.k */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16238k extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60718a;

    public C16238k(NormalMediaView normalMediaView) {
        this.f60718a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f60718a.f60638b.m72183b()) {
            this.f60718a.pause();
        }
    }
}
