package com.smartdigimkt.p1324f2;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1396r1.C18756y0;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1410t2.InterfaceC18957a;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewBaseScreenATView;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.f2.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17860b implements InterfaceC18957a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WTWebViewBaseScreenATView f66058a;

    public C17860b(WTWebViewBaseScreenATView wTWebViewBaseScreenATView) {
        this.f66058a = wTWebViewBaseScreenATView;
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76837a(int i, int i2) {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66058a;
        int i3 = WTWebViewBaseScreenATView.f69795B0;
        wTWebViewBaseScreenATView.mo77723a(i, i2);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: b */
    public final void mo76840b(int i) {
        this.f66058a.mo77757c(i);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: b */
    public final void mo76839b() {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66058a;
        int i = WTWebViewBaseScreenATView.f69795B0;
        wTWebViewBaseScreenATView.mo77722a(111);
        wTWebViewBaseScreenATView.f69101T = false;
        C19221d c19221d = wTWebViewBaseScreenATView.f69050n;
        if (c19221d != null) {
            c19221d.m78202b();
        }
        if (wTWebViewBaseScreenATView.f69113i0 == null) {
            wTWebViewBaseScreenATView.f69113i0 = new C18934n();
        }
        wTWebViewBaseScreenATView.f69113i0.m77870a(wTWebViewBaseScreenATView.getContext(), wTWebViewBaseScreenATView.f69039c, wTWebViewBaseScreenATView.f69038b, new C18756y0(wTWebViewBaseScreenATView));
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76838a(String str, String str2) {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66058a;
        C17633f c17633f = new C17633f(C4691b.f13856k, C4691b.f13845af + str + SymbolExpUtil.SYMBOL_COMMA + str2);
        int i = WTWebViewBaseScreenATView.f69795B0;
        wTWebViewBaseScreenATView.m77753a(c17633f);
        this.f66058a.mo77757c(10);
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76836a(int i) {
        if (i == 1) {
            this.f66058a.mo77722a(303);
        } else {
            this.f66058a.mo77722a(304);
        }
    }

    @Override // com.smartdigimkt.p1410t2.InterfaceC18957a
    /* JADX INFO: renamed from: a */
    public final void mo76835a() {
        WTWebViewBaseScreenATView wTWebViewBaseScreenATView = this.f66058a;
        int i = WTWebViewBaseScreenATView.f69795B0;
        BasePlayerView basePlayerView = wTWebViewBaseScreenATView.f69050n.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(0);
        }
        C19221d c19221d = this.f66058a.f69050n;
        if (c19221d != null) {
            c19221d.f70829r = true;
            c19221d.m78205c();
        }
    }
}
