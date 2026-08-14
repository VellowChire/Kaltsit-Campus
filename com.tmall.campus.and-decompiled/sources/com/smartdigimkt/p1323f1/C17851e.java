package com.smartdigimkt.p1323f1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1294b0.AbstractC17522d;
import com.smartdigimkt.p1294b0.C17523e;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.C17544k;
import com.smartdigimkt.p1297b3.RunnableC17536c;
import com.smartdigimkt.p1297b3.RunnableC17540g;
import com.smartdigimkt.p1297b3.RunnableC17542i;
import com.smartdigimkt.p1297b3.RunnableC17543j;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1329g1.InterfaceC17943h;
import com.smartdigimkt.p1335h1.C18006c;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1359l1.InterfaceC18169f;
import com.smartdigimkt.p1368m4.C18249g;
import com.smartdigimkt.p1383p1.C18446f;
import com.smartdigimkt.p1383p1.C18448h;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1417u3.C19023b;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19261y;

/* JADX INFO: renamed from: com.smartdigimkt.f1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17851e implements InterfaceC17943h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66023a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18169f f66024b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC17852f f66025c;

    public C17851e(AbstractC17852f abstractC17852f, String str, C17848b c17848b) {
        this.f66025c = abstractC17852f;
        this.f66023a = str;
        this.f66024b = c17848b;
    }

    @Override // com.smartdigimkt.p1329g1.InterfaceC17943h
    /* JADX INFO: renamed from: a */
    public final void mo76826a(C18073b c18073b) {
        String str;
        AbstractC17852f abstractC17852f = this.f66025c;
        abstractC17852f.f66030e = c18073b;
        abstractC17852f.f66034i = !TextUtils.isEmpty(c18073b.f66736u0) ? null : new C18006c(c18073b, abstractC17852f.f66028c);
        String str2 = "";
        AbstractC19070p.m77974a(33, c18073b, new C17639l(this.f66025c.f66028c, ""));
        C19023b.m77905a().m77906a(this.f66023a).f66994b = System.currentTimeMillis();
        if (!TextUtils.equals(String.valueOf(this.f66025c.f66028c.f66589b), "0")) {
            str = str2;
        } else if (this.f66025c.f66028c.f66608u) {
            str2 = "1";
            str = str2;
        } else {
            str = "0";
        }
        AbstractC19029h.m77920a(c18073b, this.f66025c.f66028c, str, C19023b.m77905a().m77906a(this.f66023a), true, AbstractC19080z.m77986a(c18073b, this.f66025c.f66028c));
        C19023b.m77905a().f70174b.remove(this.f66023a);
        this.f66025c.f66032g = true;
        InterfaceC18169f interfaceC18169f = this.f66024b;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76786b();
        }
    }

    @Override // com.smartdigimkt.p1329g1.InterfaceC17943h
    /* JADX INFO: renamed from: b */
    public final void mo76828b(C18073b c18073b) {
        int i;
        C19023b.m77905a().m77906a(this.f66023a).f66995c = System.currentTimeMillis();
        AbstractC17852f abstractC17852f = this.f66025c;
        abstractC17852f.getClass();
        if (c18073b.f66737v0 == 1) {
            C17544k c17544kM76508a = C17544k.m76508a();
            c17544kM76508a.getClass();
            C19202e.m78157a().m78165c(new RunnableC17542i(c17544kM76508a));
            if (AbstractC19247k.m78336b(abstractC17852f.f66027b, c18073b.f66781m)) {
                C17544k c17544kM76508a2 = C17544k.m76508a();
                c17544kM76508a2.getClass();
                if (c18073b.f67013r0 == 1 && ((i = c18073b.f66783o) == 1 || i == 4)) {
                    C19202e.m78157a().m78165c(new RunnableC17543j(c17544kM76508a2, c18073b));
                }
            } else {
                C17544k c17544kM76508a3 = C17544k.m76508a();
                c17544kM76508a3.getClass();
                C19202e.m78157a().m78165c(new RunnableC17540g(c17544kM76508a3, c18073b));
            }
        }
        InterfaceC18169f interfaceC18169f = this.f66024b;
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76784a();
        }
        if (!TextUtils.isEmpty(c18073b.f66754P)) {
            C18448h c18448hM77417a = C18448h.m77417a();
            Context contextM78225d = C19229g.m78213f().m78225d();
            String str = c18073b.f66754P;
            synchronized (c18448hM77417a) {
                if (!c18448hM77417a.f68205d && contextM78225d != null && !TextUtils.isEmpty(str)) {
                    String strM78366b = AbstractC19261y.m78366b(contextM78225d, "sdm_adx_rp_sdk", "mraid_js");
                    if (TextUtils.isEmpty(strM78366b) || !strM78366b.equals(str)) {
                        c18448hM77417a.f68205d = true;
                        try {
                            new C18249g(str).mo76528a(1, (InterfaceC18021b) new C18446f(c18448hM77417a, contextM78225d, str));
                        } catch (Throwable unused) {
                            c18448hM77417a.f68205d = false;
                        }
                    }
                }
            }
        }
        if (TextUtils.isEmpty(c18073b.f66766a0)) {
            return;
        }
        String str2 = C17523e.f65079g;
        AbstractC17522d.f65078a.m76498a(C19229g.m78213f().m78225d(), c18073b.f66766a0);
    }

    @Override // com.smartdigimkt.p1329g1.InterfaceC17943h
    /* JADX INFO: renamed from: a */
    public final void mo76827a(C18073b c18073b, C17633f c17633f) {
        String str;
        C19023b.m77905a().m77906a(this.f66023a).f66994b = System.currentTimeMillis();
        if (TextUtils.equals(String.valueOf(this.f66025c.f66028c.f66589b), "0")) {
            str = this.f66025c.f66028c.f66608u ? "1" : "0";
        } else {
            str = "";
        }
        AbstractC19029h.m77920a(c18073b, this.f66025c.f66028c, str, C19023b.m77905a().m77906a(this.f66023a), false, AbstractC19080z.m77986a(c18073b, this.f66025c.f66028c));
        C19023b.m77905a().f70174b.remove(this.f66023a);
        AbstractC17852f abstractC17852f = this.f66025c;
        InterfaceC18169f interfaceC18169f = this.f66024b;
        if (c18073b != null) {
            AbstractC19070p.m77974a(34, c18073b, new C17639l(abstractC17852f.f66028c, ""));
        } else {
            abstractC17852f.getClass();
        }
        try {
            C17539f c17539fM76507a = C17539f.m76507a();
            Context contextM78225d = C19229g.m78213f().m78225d();
            String str2 = abstractC17852f.f66028c.f66596i;
            c17539fM76507a.getClass();
            C19202e.m78157a().m78165c(new RunnableC17536c(c17539fM76507a, contextM78225d, str2));
        } catch (Throwable unused) {
        }
        if (interfaceC18169f != null) {
            interfaceC18169f.mo76785a(c17633f);
        }
    }
}
