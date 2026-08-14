package com.meishu.sdk.meishu_ad.nativ;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.i */
/* JADX INFO: compiled from: NormalMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16236i extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ NormalMediaView f60716a;

    public C16236i(NormalMediaView normalMediaView) {
        this.f60716a = normalMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        NormalMediaView normalMediaView = this.f60716a;
        if (normalMediaView.f60652p == 2) {
            normalMediaView.resume();
        } else {
            normalMediaView.replay();
        }
    }
}
