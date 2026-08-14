package com.xiaomi.push;

import com.xiaomi.push.C24340gv;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: renamed from: com.xiaomi.push.gs */
/* JADX INFO: loaded from: classes8.dex */
public class C24337gs implements C24462aw.b.a {

    /* JADX INFO: renamed from: a */
    public int f76846a;

    /* JADX INFO: renamed from: a */
    public AbstractC24303fl f76847a;

    /* JADX INFO: renamed from: a */
    public XMPushService f76848a;

    /* JADX INFO: renamed from: a */
    public C24462aw.b f76849a;

    /* JADX INFO: renamed from: a */
    public boolean f76851a = false;

    /* JADX INFO: renamed from: a */
    public C24462aw.c f76850a = C24462aw.c.binding;

    public C24337gs(XMPushService xMPushService, C24462aw.b bVar) {
        this.f76848a = xMPushService;
        this.f76849a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m85074a() {
        this.f76849a.m86150a(this);
        this.f76847a = this.f76848a.m85897a();
    }

    @Override // com.xiaomi.push.service.C24462aw.b.a
    /* JADX INFO: renamed from: a */
    public void mo85075a(C24462aw.c cVar, C24462aw.c cVar2, int i) {
        if (!this.f76851a && cVar == C24462aw.c.binding) {
            this.f76850a = cVar2;
            this.f76846a = i;
            this.f76851a = true;
        }
        this.f76848a.m85909a(new C24338gt(this, 4));
    }

    /* JADX INFO: renamed from: b */
    public final void m85076b() {
        this.f76849a.m86153b(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m85077c() {
        EnumC24287ew enumC24287ew;
        m85076b();
        if (this.f76851a && this.f76846a != 11) {
            C24288ex c24288exM85089a = C24342gx.m85088a().m85089a();
            int i = C24339gu.f76853a[this.f76850a.ordinal()];
            if (i == 1) {
                int i2 = this.f76846a;
                if (i2 == 17) {
                    enumC24287ew = EnumC24287ew.BIND_TCP_READ_TIMEOUT;
                } else if (i2 == 21) {
                    enumC24287ew = EnumC24287ew.BIND_TIMEOUT;
                } else {
                    try {
                        C24340gv.a aVarM85081c = C24340gv.m85081c(C24342gx.m85087a().m85084a());
                        c24288exM85089a.f76600a = aVarM85081c.f76854a.m84774a();
                        c24288exM85089a.m84790c(aVarM85081c.f76855a);
                    } catch (NullPointerException unused) {
                        c24288exM85089a = null;
                    }
                }
                c24288exM85089a.f76600a = enumC24287ew.m84774a();
            } else if (i == 3) {
                enumC24287ew = EnumC24287ew.BIND_SUCCESS;
                c24288exM85089a.f76600a = enumC24287ew.m84774a();
            }
            if (c24288exM85089a != null) {
                c24288exM85089a.m84785b(this.f76847a.mo84894a());
                c24288exM85089a.m84794d(this.f76849a.f77957b);
                c24288exM85089a.f76603b = 1;
                try {
                    c24288exM85089a.m84776a((byte) Integer.parseInt(this.f76849a.f77963g));
                } catch (NumberFormatException unused2) {
                }
                C24342gx.m85088a().m85095a(c24288exM85089a);
            }
        }
    }
}
