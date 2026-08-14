package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.f1 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18614f1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSdkSplashATView f68572a;

    public ViewOnClickListenerC18614f1(BaseSdkSplashATView baseSdkSplashATView) {
        this.f68572a = baseSdkSplashATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSdkSplashATView baseSdkSplashATView = this.f68572a;
        C19221d c19221d = baseSdkSplashATView.f69050n;
        if (c19221d == null || baseSdkSplashATView.f69131b0 == null) {
            return;
        }
        if (!(c19221d.f70819h != null ? r3.isMute() : false)) {
            this.f68572a.f69131b0.setMute(true);
            this.f68572a.f69050n.m78204b(true);
        } else {
            this.f68572a.f69131b0.setMute(false);
            this.f68572a.f69050n.m78204b(false);
        }
    }
}
