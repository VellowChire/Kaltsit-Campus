package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.SimplePlayerMediaView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.j5 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18650j5 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SimplePlayerMediaView f68616a;

    public ViewOnClickListenerC18650j5(SimplePlayerMediaView simplePlayerMediaView) {
        this.f68616a = simplePlayerMediaView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C19221d c19221d = this.f68616a.f69430b;
        if (c19221d != null) {
            BasePlayerView basePlayerView = c19221d.f70819h;
            if (basePlayerView != null) {
                c19221d.f70821j = null;
                c19221d.f70818g = null;
                basePlayerView.setListener(c19221d.f70824m);
                c19221d.f70819h.rePlayVideo();
            }
            this.f68616a.f69438j.setVisibility(8);
        }
    }
}
