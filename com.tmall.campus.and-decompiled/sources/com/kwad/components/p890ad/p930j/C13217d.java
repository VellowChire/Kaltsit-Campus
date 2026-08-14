package com.kwad.components.p890ad.p930j;

import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.request.C13938a;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.C15088h;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.internal.api.SceneImpl;

/* JADX INFO: renamed from: com.kwad.components.ad.j.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13217d implements C15088h.a {

    /* JADX INFO: renamed from: Nw */
    private static volatile C13217d f56182Nw;

    /* JADX INFO: renamed from: om */
    public static C13217d m60547om() {
        if (f56182Nw == null) {
            synchronized (C13217d.class) {
                try {
                    if (f56182Nw == null) {
                        f56182Nw = new C13217d();
                    }
                } finally {
                }
            }
        }
        return f56182Nw;
    }

    private C13217d() {
    }

    public final void init() {
        C15088h.m68625Mg().m68626a(this);
    }

    @Override // com.kwad.sdk.core.network.C15088h.a
    /* JADX INFO: renamed from: a */
    public final void mo60548a(InterfaceC15086f interfaceC15086f, int i) {
        SceneImpl scene;
        int i2;
        if (!(interfaceC15086f instanceof C13938a) || i == C15085e.aTe.errorCode || (scene = interfaceC15086f.getScene()) == null) {
            return;
        }
        long posId = scene.getPosId();
        if (i == C15085e.aSZ.errorCode) {
            i2 = 21001;
        } else {
            i2 = i == C15085e.aTd.errorCode ? 21003 : (i <= 0 || i >= 1000) ? 21004 : 21002;
        }
        C13823a.m64115vL().m64130c(posId, i2);
    }
}
