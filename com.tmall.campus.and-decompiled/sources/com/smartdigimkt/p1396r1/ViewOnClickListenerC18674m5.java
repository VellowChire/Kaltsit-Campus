package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.m5 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18674m5 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayerMediaView f68650a;

    public ViewOnClickListenerC18674m5(SimplePlayerMediaView simplePlayerMediaView) {
        this.f68650a = simplePlayerMediaView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SimplePlayerMediaView simplePlayerMediaView = this.f68650a;
        C19221d c19221d = simplePlayerMediaView.f69430b;
        if (c19221d == null || simplePlayerMediaView.f69432d == null) {
            return;
        }
        if (!(c19221d.f70819h != null ? r3.isMute() : false)) {
            this.f68650a.f69432d.setMute(true);
            this.f68650a.f69430b.m78204b(true);
        } else {
            this.f68650a.f69432d.setMute(false);
            this.f68650a.f69430b.m78204b(false);
        }
    }
}
