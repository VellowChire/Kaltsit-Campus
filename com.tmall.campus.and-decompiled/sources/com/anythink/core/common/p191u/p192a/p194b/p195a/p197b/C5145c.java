package com.anythink.core.common.p191u.p192a.p194b.p195a.p197b;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4593r;
import com.anythink.core.common.p157m.C4921y;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p157m.p162d.C4900h;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p192a.C5136b;
import com.anythink.core.common.p191u.p192a.p193a.C5135b;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5141c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.List;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5145c {

    /* JADX INFO: renamed from: a */
    List<C5141c> f17328a;

    /* JADX INFO: renamed from: c */
    private final String f17330c = C5145c.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private AbstractC4898f.a f17331d = new AbstractC4898f.a() { // from class: com.anythink.core.common.u.a.b.a.b.c.1
        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11755a(Object obj) {
            C5145c c5145c = C5145c.this;
            if (c5145c.f17328a != null) {
                C5135b.m13935a(C4593r.m8605a(c5145c.f17329b)).m13940a(C5145c.this.f17328a);
                C5136b.m13945a().m13953b(Common.tkStr);
            }
        }

        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11756a(Throwable th) {
            C5145c c5145c = C5145c.this;
            if (c5145c.f17328a != null) {
                C5135b.m13935a(C4593r.m8605a(c5145c.f17329b)).m13943b(C5145c.this.f17328a);
                C5136b.m13945a().m13951a(Common.tkStr);
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private InterfaceC4915s f17332e = new InterfaceC4915s() { // from class: com.anythink.core.common.u.a.b.a.b.c.2
        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadCanceled(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadStart(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadFinish(int i, Object obj) {
            C5145c c5145c = C5145c.this;
            if (c5145c.f17328a != null) {
                C5135b.m13935a(C4593r.m8605a(c5145c.f17329b)).m13940a(C5145c.this.f17328a);
                C5136b.m13945a().m13953b(Common.tkStr);
            }
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadError(int i, String str, AdError adError) {
            C5145c c5145c = C5145c.this;
            if (c5145c.f17328a != null) {
                C5135b.m13935a(C4593r.m8605a(c5145c.f17329b)).m13943b(C5145c.this.f17328a);
                C5136b.m13945a().m13951a(Common.tkStr);
            }
        }
    };

    /* JADX INFO: renamed from: b */
    private Context f17329b = C4569s.m8182b().m8317g();

    /* JADX INFO: renamed from: a */
    public final void m13988a(boolean z) {
        List<C5141c> list;
        if (C4569s.m8182b().m8277a()) {
            C5135b c5135bM13935a = C5135b.m13935a(C4593r.m8605a(this.f17329b));
            C5133a.m13904a();
            List<C5141c> listM13942a = c5135bM13935a.m13942a(C5133a.m13908i().m13921a(), z);
            this.f17328a = listM13942a;
            if (listM13942a == null || listM13942a.isEmpty() || (list = this.f17328a) == null || list.isEmpty()) {
                return;
            }
            C5263b c5263bM15374b = C5265d.m15352a(this.f17329b).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                int iM15285x = c5263bM15374b.m15285x();
                if (iM15285x == 1) {
                    C4900h c4900h = new C4900h(this.f17328a);
                    c4900h.m11760a(1, c5263bM15374b.m15284w());
                    c4900h.m11761a(this.f17331d);
                    return;
                } else {
                    if (iM15285x == 2) {
                        new C4921y(this.f17329b, c5263bM15374b.m15285x(), this.f17328a).mo7194a(0, this.f17332e);
                        C4900h c4900h2 = new C4900h(this.f17328a);
                        c4900h2.m11760a(2, c5263bM15374b.m15284w());
                        c4900h2.m11761a(this.f17331d);
                        return;
                    }
                    new C4921y(this.f17329b, c5263bM15374b.m15285x(), this.f17328a).mo7194a(0, this.f17332e);
                    return;
                }
            }
            new C4921y(this.f17329b, 0, this.f17328a).mo7194a(0, this.f17332e);
        }
    }
}
