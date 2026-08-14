package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4949e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4964i;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4966k;
import com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4977i;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4975g implements InterfaceC4958c {

    /* JADX INFO: renamed from: b */
    private static final String f15894b = "connection";

    /* JADX INFO: renamed from: c */
    private static final String f15895c = "host";

    /* JADX INFO: renamed from: i */
    private static final String f15901i = "upgrade";

    /* JADX INFO: renamed from: l */
    private final InterfaceC5031w.a f15904l;

    /* JADX INFO: renamed from: m */
    private final C4949e f15905m;

    /* JADX INFO: renamed from: n */
    private final C4974f f15906n;

    /* JADX INFO: renamed from: o */
    private volatile C4977i f15907o;

    /* JADX INFO: renamed from: p */
    private final EnumC5000ab f15908p;

    /* JADX INFO: renamed from: q */
    private volatile boolean f15909q;

    /* JADX INFO: renamed from: d */
    private static final String f15896d = "keep-alive";

    /* JADX INFO: renamed from: e */
    private static final String f15897e = "proxy-connection";

    /* JADX INFO: renamed from: g */
    private static final String f15899g = "te";

    /* JADX INFO: renamed from: f */
    private static final String f15898f = "transfer-encoding";

    /* JADX INFO: renamed from: h */
    private static final String f15900h = "encoding";

    /* JADX INFO: renamed from: j */
    private static final List<String> f15902j = C4955c.m12079a("connection", "host", f15896d, f15897e, f15899g, f15898f, f15900h, "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: k */
    private static final List<String> f15903k = C4955c.m12079a("connection", "host", f15896d, f15897e, f15899g, f15898f, f15900h, "upgrade");

    public C4975g(C5034z c5034z, C4949e c4949e, InterfaceC5031w.a aVar, C4974f c4974f) {
        this.f15905m = c4949e;
        this.f15904l = aVar;
        this.f15906n = c4974f;
        List<EnumC5000ab> listM12976q = c5034z.m12976q();
        EnumC5000ab enumC5000ab = EnumC5000ab.H2_PRIOR_KNOWLEDGE;
        this.f15908p = listM12976q.contains(enumC5000ab) ? enumC5000ab : EnumC5000ab.HTTP_2;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final C4949e mo12106a() {
        return this.f15905m;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final InterfaceC5056v mo12108a(C5002ad c5002ad, long j) {
        return this.f15907o.m12328f();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final void mo12109a(C5002ad c5002ad) throws IOException {
        if (this.f15907o != null) {
            return;
        }
        boolean z = c5002ad.m12523d() != null;
        C5029u c5029uM12522c = c5002ad.m12522c();
        ArrayList arrayList = new ArrayList(c5029uM12522c.m12818a() + 4);
        arrayList.add(new C4971c(C4971c.f15762h, c5002ad.m12520b()));
        arrayList.add(new C4971c(C4971c.f15763i, C4964i.m12162a(c5002ad.m12518a())));
        String strM12519a = c5002ad.m12519a("Host");
        if (strM12519a != null) {
            arrayList.add(new C4971c(C4971c.f15765k, strM12519a));
        }
        arrayList.add(new C4971c(C4971c.f15764j, c5002ad.m12518a().m12872b()));
        int iM12818a = c5029uM12522c.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            String lowerCase = c5029uM12522c.m12819a(i).toLowerCase(Locale.US);
            if (!f15902j.contains(lowerCase) || (lowerCase.equals(f15899g) && c5029uM12522c.m12822b(i).equals("trailers"))) {
                arrayList.add(new C4971c(lowerCase, c5029uM12522c.m12822b(i)));
            }
        }
        this.f15907o = this.f15906n.m12256a(arrayList, z);
        if (this.f15909q) {
            this.f15907o.m12318a(EnumC4970b.CANCEL);
            throw new IOException("Canceled");
        }
        C4977i.c cVar = this.f15907o.f15927f;
        long jMo12154e = this.f15904l.mo12154e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.mo13210a(jMo12154e, timeUnit);
        this.f15907o.f15928g.mo13210a(this.f15904l.mo12155f(), timeUnit);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: b */
    public final void mo12111b() {
        this.f15906n.f15843r.m12355b();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: c */
    public final void mo12112c() {
        this.f15907o.m12328f().close();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final C5004af.a mo12107a(boolean z) throws ProtocolException {
        C5029u c5029uM12325c = this.f15907o.m12325c();
        EnumC5000ab enumC5000ab = this.f15908p;
        C5029u.a aVar = new C5029u.a();
        int iM12818a = c5029uM12325c.m12818a();
        C4966k c4966kM12170a = null;
        for (int i = 0; i < iM12818a; i++) {
            String strM12819a = c5029uM12325c.m12819a(i);
            String strM12822b = c5029uM12325c.m12822b(i);
            if (strM12819a.equals(":status")) {
                c4966kM12170a = C4966k.m12170a("HTTP/1.1 ".concat(String.valueOf(strM12822b)));
            } else if (!f15903k.contains(strM12819a)) {
                AbstractC4937a.f15492a.mo11894a(aVar, strM12819a, strM12822b);
            }
        }
        if (c4966kM12170a == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C5004af.a aVarM12589a = new C5004af.a().m12584a(enumC5000ab).m12582a(c4966kM12170a.f15707e).m12590a(c4966kM12170a.f15708f).m12589a(aVar.m12832a());
        if (z && AbstractC4937a.f15492a.mo11887a(aVarM12589a) == 100) {
            return null;
        }
        return aVarM12589a;
    }

    /* JADX INFO: renamed from: b */
    private static List<C4971c> m12292b(C5002ad c5002ad) {
        C5029u c5029uM12522c = c5002ad.m12522c();
        ArrayList arrayList = new ArrayList(c5029uM12522c.m12818a() + 4);
        arrayList.add(new C4971c(C4971c.f15762h, c5002ad.m12520b()));
        arrayList.add(new C4971c(C4971c.f15763i, C4964i.m12162a(c5002ad.m12518a())));
        String strM12519a = c5002ad.m12519a("Host");
        if (strM12519a != null) {
            arrayList.add(new C4971c(C4971c.f15765k, strM12519a));
        }
        arrayList.add(new C4971c(C4971c.f15764j, c5002ad.m12518a().m12872b()));
        int iM12818a = c5029uM12522c.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            String lowerCase = c5029uM12522c.m12819a(i).toLowerCase(Locale.US);
            if (!f15902j.contains(lowerCase) || (lowerCase.equals(f15899g) && c5029uM12522c.m12822b(i).equals("trailers"))) {
                arrayList.add(new C4971c(lowerCase, c5029uM12522c.m12822b(i)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static C5004af.a m12291a(C5029u c5029u, EnumC5000ab enumC5000ab) throws ProtocolException {
        C5029u.a aVar = new C5029u.a();
        int iM12818a = c5029u.m12818a();
        C4966k c4966kM12170a = null;
        for (int i = 0; i < iM12818a; i++) {
            String strM12819a = c5029u.m12819a(i);
            String strM12822b = c5029u.m12822b(i);
            if (strM12819a.equals(":status")) {
                c4966kM12170a = C4966k.m12170a("HTTP/1.1 ".concat(String.valueOf(strM12822b)));
            } else if (!f15903k.contains(strM12819a)) {
                AbstractC4937a.f15492a.mo11894a(aVar, strM12819a, strM12822b);
            }
        }
        if (c4966kM12170a == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new C5004af.a().m12584a(enumC5000ab).m12582a(c4966kM12170a.f15707e).m12590a(c4966kM12170a.f15708f).m12589a(aVar.m12832a());
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final long mo12105a(C5004af c5004af) {
        return C4960e.m12120a(c5004af);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: b */
    public final InterfaceC5057w mo12110b(C5004af c5004af) {
        return this.f15907o.m12327e();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: d */
    public final C5029u mo12113d() {
        return this.f15907o.m12326d();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: e */
    public final void mo12114e() {
        this.f15909q = true;
        if (this.f15907o != null) {
            this.f15907o.m12318a(EnumC4970b.CANCEL);
        }
    }
}
