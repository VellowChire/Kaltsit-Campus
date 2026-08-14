package com.meishu.sdk.meishu_ad.reward;

import android.view.View;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.c */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16252c extends ViewOnClickListenerC16039o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60774a;

    public C16252c(FullScreenMediaView fullScreenMediaView) {
        this.f60774a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
    public void safeOnClick(View view) {
        if (this.f60774a.f60754a.m72183b()) {
            FullScreenMediaView fullScreenMediaView = this.f60774a;
            fullScreenMediaView.f60754a.m72184c();
            fullScreenMediaView.m72118d();
            InterfaceC16232e interfaceC16232e = fullScreenMediaView.f60760g;
            if (interfaceC16232e != null) {
                interfaceC16232e.onVideoPause();
            }
        }
    }
}
