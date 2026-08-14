package com.smartdigimkt.p1324f2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1396r1.C18599d2;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1410t2.InterfaceC18957a;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewSplashATView;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.f2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17864f implements InterfaceC18957a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebViewSplashATView f66062a;

    public C17864f(WTWebViewSplashATView wTWebViewSplashATView) {
        this.f66062a = wTWebViewSplashATView;
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76837a(int i, int i2) {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66062a;
        int i3 = WTWebViewSplashATView.f69797j0;
        wTWebViewSplashATView.mo77723a(i, i2);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: b */
    public final void mo76840b(int i) {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66062a;
        int i2 = WTWebViewSplashATView.f69797j0;
        wTWebViewSplashATView.mo77742a(i, true);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76838a(String str, String str2) {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66062a;
        C17633f c17633f = new C17633f(C4691b.f13856k, C4691b.f13845af + str + SymbolExpUtil.SYMBOL_COMMA + str2);
        int i = WTWebViewSplashATView.f69797j0;
        wTWebViewSplashATView.m77781a(c17633f);
        this.f66062a.mo77742a(10, true);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: b */
    public final void mo76839b() {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66062a;
        int i = WTWebViewSplashATView.f69797j0;
        wTWebViewSplashATView.mo77722a(111);
        if (wTWebViewSplashATView.f69162O == null) {
            wTWebViewSplashATView.f69162O = new C18934n();
        }
        wTWebViewSplashATView.f69162O.m77870a(wTWebViewSplashATView.getContext(), wTWebViewSplashATView.f69039c, wTWebViewSplashATView.f69038b, new C18599d2(wTWebViewSplashATView));
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76836a(int i) {
        if (i == 1) {
            this.f66062a.mo77722a(303);
        } else {
            this.f66062a.mo77722a(304);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76835a() {
        WTWebViewSplashATView wTWebViewSplashATView = this.f66062a;
        int i = WTWebViewSplashATView.f69797j0;
        BasePlayerView basePlayerView = wTWebViewSplashATView.f69050n.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(0);
        }
        this.f66062a.m77776q();
    }
}
