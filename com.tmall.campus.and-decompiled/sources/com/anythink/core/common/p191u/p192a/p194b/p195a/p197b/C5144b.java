package com.anythink.core.common.p191u.p192a.p194b.p195a.p197b;

import android.content.Context;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4593r;
import com.anythink.core.common.p157m.C4901e;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p157m.p162d.C4894b;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p191u.p192a.C5136b;
import com.anythink.core.common.p191u.p192a.p193a.C5134a;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p196a.C5139a;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5144b {

    /* JADX INFO: renamed from: a */
    List<C5139a> f17321a;

    /* JADX INFO: renamed from: b */
    private final String f17322b = C5144b.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private AbstractC4898f.a f17324d = new AbstractC4898f.a() { // from class: com.anythink.core.common.u.a.b.a.b.b.1
        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11755a(Object obj) {
            C5144b c5144b = C5144b.this;
            if (c5144b.f17321a != null) {
                C5134a.m13925a(C4593r.m8605a(c5144b.f17323c)).m13931a(C5144b.this.f17321a);
            }
            C5136b.m13945a().m13953b("da");
        }

        @Override // com.anythink.core.common.p157m.p162d.AbstractC4898f.a
        /* JADX INFO: renamed from: a */
        public final void mo11756a(Throwable th) {
            C5144b c5144b = C5144b.this;
            if (c5144b.f17321a != null) {
                C5134a.m13925a(C4593r.m8605a(c5144b.f17323c)).m13934b(C5144b.this.f17321a);
                C5136b.m13945a().m13951a("da");
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private InterfaceC4915s f17325e = new InterfaceC4915s() { // from class: com.anythink.core.common.u.a.b.a.b.b.2
        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadCanceled(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadStart(int i) {
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadFinish(int i, Object obj) {
            C5144b c5144b = C5144b.this;
            if (c5144b.f17321a != null) {
                C5134a.m13925a(C4593r.m8605a(c5144b.f17323c)).m13931a(C5144b.this.f17321a);
            }
            C5136b.m13945a().m13953b("da");
        }

        @Override // com.anythink.core.common.p157m.InterfaceC4915s
        public final void onLoadError(int i, String str, AdError adError) {
            C5144b c5144b = C5144b.this;
            if (c5144b.f17321a != null) {
                C5134a.m13925a(C4593r.m8605a(c5144b.f17323c)).m13934b(C5144b.this.f17321a);
                C5136b.m13945a().m13951a("da");
            }
        }
    };

    /* JADX INFO: renamed from: c */
    private Context f17323c = C4569s.m8182b().m8317g();

    /* JADX INFO: renamed from: a */
    public final void m13986a(boolean z) {
        if (C4569s.m8182b().m8277a()) {
            C5134a c5134aM13925a = C5134a.m13925a(C4593r.m8605a(this.f17323c));
            C5133a.m13904a();
            List<C5139a> listM13933a = c5134aM13925a.m13933a(C5133a.m13908i().m13923b(), z);
            this.f17321a = listM13933a;
            if (listM13933a == null || listM13933a.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<C5139a> it = this.f17321a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f17303e);
            }
            C5263b c5263bM15374b = C5265d.m15352a(this.f17323c).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                if (c5263bM15374b.m15285x() == 1) {
                    C4894b c4894b = new C4894b(arrayList);
                    c4894b.m11760a(1, c5263bM15374b.m15284w());
                    c4894b.m11751g();
                    c4894b.m11761a(this.f17324d);
                    return;
                }
                C4901e c4901e = new C4901e(this.f17323c, c5263bM15374b.m15285x(), arrayList);
                c4901e.m11768t();
                c4901e.mo7194a(0, this.f17325e);
                return;
            }
            C4901e c4901e2 = new C4901e(this.f17323c, 0, arrayList);
            c4901e2.m11768t();
            c4901e2.mo7194a(0, this.f17325e);
        }
    }
}
