package com.meishu.sdk.platform.p1179ms.recycler;

import android.view.ViewGroup;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.view.FeedAdOverlayManager;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.m */
/* JADX INFO: compiled from: MeishuRecyclerAdDataAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16496m implements FeedAdOverlayManager.OnOverlayTriggerAction {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f61360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16495l f61361b;

    public C16496m(C16495l c16495l, ViewGroup viewGroup) {
        this.f61361b = c16495l;
        this.f61360a = viewGroup;
    }

    @Override // com.meishu.sdk.core.view.FeedAdOverlayManager.OnOverlayTriggerAction
    public void onOverlayAttached() {
        try {
            C16110p1.m71948a(this.f61361b.f61325b.mo72070a().getEventUrl(), 29, 0, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.view.FeedAdOverlayManager.OnOverlayTriggerAction
    public void onTrigger(boolean z, boolean z2, float f, float f2, long j, float f3, float f4, int i) {
        RecylcerAdInteractionListener recylcerAdInteractionListener;
        C16495l c16495l = this.f61361b;
        if (c16495l.f61328e) {
            if (!z2) {
                try {
                    C16110p1.m71948a(c16495l.f61325b.mo72070a().getEventUrl(), 30, 0, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            C16088i0.m71908a(this.f61361b.f61325b, this.f61360a);
            if (z) {
                this.f61361b.m72263a(this.f61360a, f, f2, j, f3, f4, i, true);
                return;
            }
            try {
                if (this.f61361b.f61325b.mo72070a().getCbc() == 0 && (recylcerAdInteractionListener = this.f61361b.f61327d) != null) {
                    recylcerAdInteractionListener.onAdClicked();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C16502s.m72271a(this.f61361b.f61325b, f, f2, j, f3, f4);
            this.f61361b.f61325b.mo72070a().setClkActType(1);
            C16078f.m71862a((InterfaceC16465c) this.f61361b.f61325b, true);
        }
    }
}
