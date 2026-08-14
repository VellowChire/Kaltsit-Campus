package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1404s3.C18865b;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1417u3.C19023b;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.z.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C19281q {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f71073o = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f71074a;

    /* JADX INFO: renamed from: b */
    public final int f71075b;

    /* JADX INFO: renamed from: c */
    public String f71076c;

    /* JADX INFO: renamed from: d */
    public ArrayList f71077d;

    /* JADX INFO: renamed from: e */
    public InterfaceC19280p f71078e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18074c f71079f;

    /* JADX INFO: renamed from: g */
    public final AbstractC18075d f71080g;

    /* JADX INFO: renamed from: h */
    public final C18016a f71081h;

    /* JADX INFO: renamed from: i */
    public final C19265b f71082i;

    /* JADX INFO: renamed from: k */
    public volatile boolean f71084k;

    /* JADX INFO: renamed from: j */
    public final C19267c f71083j = new C19267c(this);

    /* JADX INFO: renamed from: l */
    public boolean f71085l = false;

    /* JADX INFO: renamed from: m */
    public boolean f71086m = false;

    /* JADX INFO: renamed from: n */
    public boolean f71087n = false;

    public C19281q(String str, boolean z, AbstractC18074c abstractC18074c, C18016a c18016a) {
        this.f71074a = z;
        this.f71079f = abstractC18074c;
        this.f71081h = c18016a;
        AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
        if (abstractC18075d != null) {
            this.f71080g = abstractC18075d;
        } else {
            this.f71080g = c18016a.f66605r;
        }
        this.f71075b = this.f71080g.f66916p;
        C19265b c19265b = new C19265b();
        this.f71082i = c19265b;
        c19265b.f71049d = new C19279o(this);
    }

    /* JADX INFO: renamed from: a */
    public static void m78376a(C19281q c19281q) {
        c19281q.getClass();
        C19284t c19284tM78391a = C19284t.m78391a();
        synchronized (c19284tM78391a) {
            try {
                int size = c19284tM78391a.f71093a.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        i = -1;
                        break;
                    } else if (c19281q == c19284tM78391a.f71093a.get(i)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    c19284tM78391a.f71093a.remove(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C18969g.m77886a().mo77881a(c19281q.f71083j);
    }

    /* JADX INFO: renamed from: b */
    public final void m78380b() {
        AbstractC18074c abstractC18074c = this.f71079f;
        AbstractC18075d abstractC18075d = this.f71080g;
        boolean z = this.f71081h.f66608u;
        ArrayList arrayListMo77077b = abstractC18074c.mo77077b(abstractC18075d);
        arrayListMo77077b.size();
        if (arrayListMo77077b.size() > 0) {
            for (int i = 0; i < arrayListMo77077b.size(); i++) {
                String str = (String) arrayListMo77077b.get(i);
                if (!AbstractC19283s.m78383a(1, str)) {
                    new C19285u(this.f71074a, this.f71079f, str).m77576b();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0170 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:59:0x00fa, B:61:0x010b, B:64:0x011f, B:78:0x0154, B:80:0x0170, B:90:0x01aa, B:67:0x0126, B:70:0x012f, B:72:0x0139, B:75:0x0144, B:77:0x014c, B:81:0x0179, B:83:0x0183, B:86:0x018a, B:88:0x0190, B:89:0x019b, B:91:0x01ae), top: B:96:0x00fa }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m78381c() {
        C18865b c18865b;
        boolean zM78379a = m78379a();
        if (zM78379a) {
            AbstractC18075d abstractC18075d = this.f71080g;
            if (abstractC18075d != null) {
                abstractC18075d.f66858V = 1;
            }
            m78377a(1);
        }
        ArrayList arrayListMo77073a = this.f71079f.mo77073a(this.f71080g, this.f71081h.f66608u);
        if (arrayListMo77073a == null) {
            m78378a(new C17633f(C4691b.f13858m, "Incomplete resource allocation! MissResource: " + this.f71079f.mo76846a()));
            return;
        }
        int size = arrayListMo77073a.size();
        if (size == 0) {
            m78380b();
            m78377a(1);
            return;
        }
        this.f71077d = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = (String) arrayListMo77073a.get(i);
            if (!TextUtils.isEmpty(str)) {
                if (this.f71079f.m77075a(str)) {
                    if (zM78379a) {
                        AbstractC18074c abstractC18074c = this.f71079f;
                        HashMap map = AbstractC19283s.f71089a;
                        if (abstractC18074c != null) {
                            String str2 = abstractC18074c.f66777i;
                            if (!TextUtils.isEmpty(str2) && C17534a0.m76505a().m76506a(str2) >= 100) {
                            }
                        } else if (!this.f71077d.contains(str)) {
                            int i2 = this.f71080g.f66852T;
                            this.f71077d.add(str);
                        }
                    } else if (!AbstractC19283s.m78387a(this.f71079f, this.f71080g)) {
                    }
                } else if (!AbstractC19283s.m78383a(1, str) && !this.f71077d.contains(str)) {
                    this.f71077d.add(str);
                }
            }
        }
        if (AbstractC19080z.m77993c(this.f71079f, this.f71081h) && this.f71079f.m77082g() && AbstractC19283s.m78387a(this.f71079f, this.f71080g) && !TextUtils.isEmpty(this.f71079f.f66774f)) {
            this.f71077d.remove(this.f71079f.f66774f);
        }
        int size2 = this.f71077d.size();
        if (size2 == 0) {
            m78380b();
            m78377a(1);
            return;
        }
        synchronized (this) {
            try {
                C19284t.m78391a().m78393a(this);
                ArrayList arrayList = new ArrayList(this.f71077d);
                for (int i3 = 0; i3 < size2; i3++) {
                    String str3 = (String) arrayList.get(i3);
                    boolean zM77075a = this.f71079f.m77075a(str3);
                    AbstractC18075d abstractC18075d2 = this.f71080g;
                    int i4 = abstractC18075d2.f66852T;
                    if (!zM77075a) {
                        Integer num = (Integer) AbstractC19283s.f71089a.get(str3);
                        if (num == null || num.intValue() != 0) {
                            if (AbstractC19283s.m78383a(1, str3)) {
                                AbstractC19283s.m78388b(100, str3);
                                C19284t.m78391a().m78392a(100, str3);
                            } else {
                                AbstractC19283s.m78388b(0, str3);
                                new C19285u(this.f71074a, this.f71079f, str3).m77576b();
                            }
                        }
                    } else if (zM78379a) {
                        AbstractC18074c abstractC18074c2 = this.f71079f;
                        HashMap map2 = AbstractC19283s.f71089a;
                        if (abstractC18074c2 != null) {
                            String str4 = abstractC18074c2.f66777i;
                            if (!TextUtils.isEmpty(str4) && C17534a0.m76505a().m76506a(str4) >= 100) {
                                C19284t.m78391a().m78392a(100, str3);
                            }
                        }
                        C19288x c19288x = new C19288x(this.f71079f, this.f71080g, this.f71081h);
                        c19288x.f71105f = System.currentTimeMillis();
                        c18865b = c19288x.f71102c;
                        c18865b.m77607c();
                        if (!c18865b.m77607c()) {
                            c18865b.m77608d();
                            c18865b.f68878g = 1;
                            c18865b.m77576b();
                        }
                    } else if (AbstractC19283s.m78387a(this.f71079f, abstractC18075d2)) {
                        C19284t.m78391a().m78392a(i4, str3);
                    } else {
                        C19288x c19288x2 = new C19288x(this.f71079f, this.f71080g, this.f71081h);
                        c19288x2.f71105f = System.currentTimeMillis();
                        c18865b = c19288x2.f71102c;
                        c18865b.m77607c();
                        if (!c18865b.m77607c()) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m78380b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m78379a() {
        AbstractC18075d abstractC18075d = this.f71080g;
        int i = abstractC18075d != null ? abstractC18075d.f66861W : 2;
        AbstractC18074c abstractC18074c = this.f71079f;
        return i == 1 && !(abstractC18074c != null && abstractC18074c.m77080d() == 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m78377a(int i) {
        int i2;
        boolean z = this.f71086m;
        if (i == 1 && !this.f71085l) {
            this.f71085l = true;
            if (z) {
                AbstractC18074c abstractC18074c = this.f71079f;
                synchronized (abstractC18074c) {
                    i2 = abstractC18074c.f66747I;
                }
                if (i2 <= 0 && this.f71079f.m77076b() <= 0) {
                    C19202e.m78157a().m78163a(new RunnableC19268d(this), 0L, 4);
                } else {
                    this.f71079f.m77079c();
                    this.f71079f.m77076b();
                    m78377a(3);
                }
            } else {
                C19202e.m78157a().m78163a(new RunnableC19278n(this), 0L, 4);
            }
            if (this.f71087n) {
                if (!AbstractC19283s.m78387a(this.f71079f, this.f71080g)) {
                    m78377a(4);
                } else {
                    AbstractC18074c abstractC18074c2 = this.f71079f;
                    if (abstractC18074c2.f66749K > 0 && abstractC18074c2.f66750L > 0) {
                        m78377a(4);
                    } else {
                        C19023b c19023bM77905a = C19023b.m77905a();
                        C18016a c18016a = this.f71081h;
                        c19023bM77905a.getClass();
                        C19023b.m77905a().m77906a(c18016a.f66593f + "_ " + c18016a.f66592e).f66998f = System.currentTimeMillis();
                        C19202e.m78157a().m78165c(new RunnableC19270f(this));
                    }
                }
            }
        }
        C19265b c19265b = this.f71082i;
        if (c19265b == null || c19265b.f71046a.get() || c19265b.f71048c.contains(Integer.valueOf(i))) {
            return;
        }
        c19265b.f71048c.add(Integer.valueOf(i));
        c19265b.f71047b.get();
        if (c19265b.f71047b.decrementAndGet() == 0) {
            c19265b.f71046a.set(true);
            C19279o c19279o = c19265b.f71049d;
            if (c19279o != null) {
                InterfaceC19280p interfaceC19280p = c19279o.f71072a.f71078e;
                if (interfaceC19280p != null) {
                    interfaceC19280p.mo76922a();
                }
                m78376a(c19279o.f71072a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78378a(C17633f c17633f) {
        c17633f.m76608a();
        this.f71084k = true;
        C19265b c19265b = this.f71082i;
        if (c19265b == null || c19265b.f71046a.get()) {
            return;
        }
        c19265b.f71046a.set(true);
        C19279o c19279o = c19265b.f71049d;
        if (c19279o != null) {
            InterfaceC19280p interfaceC19280p = c19279o.f71072a.f71078e;
            if (interfaceC19280p != null) {
                interfaceC19280p.mo76923a(c17633f);
            }
            m78376a(c19279o.f71072a);
        }
    }
}
