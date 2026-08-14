package com.smartdigimkt.p1396r1;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.n4 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18681n4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18689o4 f68660a;

    public RunnableC18681n4(RunnableC18689o4 runnableC18689o4) {
        this.f68660a = runnableC18689o4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView playerView = this.f68660a.f68667a;
        C17633f c17633f = new C17633f(C4691b.f13856k, "Video player error!Buffer timeout");
        String str = PlayerView.TAG;
        InterfaceC19011k interfaceC19011k = playerView.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77559a(c17633f);
        }
        if (playerView.f69525r) {
            return;
        }
        playerView.f69522o = null;
    }
}
