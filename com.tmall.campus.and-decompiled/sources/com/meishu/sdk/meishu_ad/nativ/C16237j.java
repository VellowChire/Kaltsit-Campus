package com.meishu.sdk.meishu_ad.nativ;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.j */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16237j extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60717a;

    public C16237j(NormalMediaView normalMediaView) {
        this.f60717a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f60717a.f60638b.m72183b()) {
            return;
        }
        this.f60717a.resume();
    }
}
