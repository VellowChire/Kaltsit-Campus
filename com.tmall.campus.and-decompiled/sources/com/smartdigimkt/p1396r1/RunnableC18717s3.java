package com.smartdigimkt.p1396r1;

import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1365m1.RunnableC18223q;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidContainerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.s3 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18717s3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f68706a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f68707b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68708c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MraidContainerView f68709d;

    public RunnableC18717s3(MraidContainerView mraidContainerView, String str, String str2, int i) {
        this.f68709d = mraidContainerView;
        this.f68706a = str;
        this.f68707b = str2;
        this.f68708c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f68709d.f69300f = new MraidWebView(C19229g.m78213f().m78225d());
            MraidContainerView mraidContainerView = this.f68709d;
            if (mraidContainerView.f69309o && mraidContainerView.f69300f.getParent() == null) {
                mraidContainerView.f69300f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                mraidContainerView.addView(mraidContainerView.f69300f);
            }
            String str = this.f68706a;
            String str2 = this.f68707b;
            MraidContainerView mraidContainerView2 = this.f68709d;
            MraidWebView mraidWebView = mraidContainerView2.f69300f;
            C18710r3 c18710r3 = new C18710r3(this);
            AbstractC18074c abstractC18074c = mraidContainerView2.f69295a;
            C18016a c18016a = mraidContainerView2.f69296b;
            int i = this.f68708c;
            boolean z = mraidContainerView2.f69309o;
            if (mraidWebView == null) {
                return;
            }
            C19202e.m78157a().m78162a(new RunnableC18223q(c18016a, abstractC18074c, i, z, str2, c18710r3, mraidWebView, str));
        } catch (Throwable th) {
            this.f68709d.f69304j = false;
            int i2 = MraidContainerView.ENDCARD_INIT;
            th.getMessage();
            C18648j3 c18648j3 = this.f68709d.f69298d;
            if (c18648j3 != null && c18648j3.f68613b != null) {
                c18648j3.f68612a.post(new RunnableC18640i3(c18648j3));
            }
            InterfaceC18731u3 interfaceC18731u3 = this.f68709d.f69301g;
            if (interfaceC18731u3 != null) {
                th.getMessage();
                interfaceC18731u3.mo77553b();
            }
        }
    }
}
