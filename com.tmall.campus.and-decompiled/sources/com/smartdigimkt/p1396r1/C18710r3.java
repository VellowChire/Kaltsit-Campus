package com.smartdigimkt.p1396r1;

import android.widget.FrameLayout;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1365m1.InterfaceC18224r;
import com.smartdigimkt.sdk.basead.p1406ui.ClickToReLoadView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidContainerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.r3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18710r3 implements InterfaceC18224r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18717s3 f68693a;

    public C18710r3(RunnableC18717s3 runnableC18717s3) {
        this.f68693a = runnableC18717s3;
    }

    @Override // com.smartdigimkt.p1365m1.InterfaceC18224r
    /* JADX INFO: renamed from: a */
    public final void mo77287a() {
        int i = MraidContainerView.ENDCARD_INIT;
        MraidContainerView mraidContainerView = this.f68693a.f68709d;
        mraidContainerView.f69304j = false;
        mraidContainerView.m77792a();
        C18648j3 c18648j3 = this.f68693a.f68709d.f69298d;
        if (c18648j3 == null || c18648j3.f68613b == null) {
            return;
        }
        c18648j3.f68612a.post(new RunnableC18640i3(c18648j3));
    }

    @Override // com.smartdigimkt.p1365m1.InterfaceC18224r
    /* JADX INFO: renamed from: a */
    public final void mo77288a(C17633f c17633f) {
        this.f68693a.f68709d.f69304j = false;
        int i = MraidContainerView.ENDCARD_INIT;
        c17633f.m76608a();
        MraidContainerView mraidContainerView = this.f68693a.f68709d;
        if (mraidContainerView.f69299e == null) {
            ClickToReLoadView clickToReLoadView = new ClickToReLoadView(mraidContainerView.getContext());
            mraidContainerView.f69299e = clickToReLoadView;
            clickToReLoadView.setListener(new C18724t3(mraidContainerView));
        }
        mraidContainerView.addView(mraidContainerView.f69299e, new FrameLayout.LayoutParams(-1, -1));
        C18648j3 c18648j3 = this.f68693a.f68709d.f69298d;
        if (c18648j3 == null || c18648j3.f68613b == null) {
            return;
        }
        c18648j3.f68612a.post(new RunnableC18640i3(c18648j3));
    }
}
