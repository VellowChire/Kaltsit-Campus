package com.anythink.core.common.p164n.p166b.p167a.p168a;

import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p168a.C4940c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4961f;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4963h;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4938a implements InterfaceC5031w {

    /* JADX INFO: renamed from: a */
    final InterfaceC4943f f15493a;

    public C4938a(InterfaceC4943f interfaceC4943f) {
        this.f15493a = interfaceC4943f;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w
    /* JADX INFO: renamed from: a */
    public final C5004af mo11901a(InterfaceC5031w.a aVar) {
        InterfaceC5056v interfaceC5056vMo11905b;
        InterfaceC4943f interfaceC4943f = this.f15493a;
        C5004af c5004afMo11957a = interfaceC4943f != null ? interfaceC4943f.mo11957a(aVar.mo12145a()) : null;
        C4940c c4940cM11912a = new C4940c.a(System.currentTimeMillis(), aVar.mo12145a(), c5004afMo11957a).m11912a();
        C5002ad c5002ad = c4940cM11912a.f15499a;
        C5004af c5004af = c4940cM11912a.f15500b;
        InterfaceC4943f interfaceC4943f2 = this.f15493a;
        if (interfaceC4943f2 != null) {
            interfaceC4943f2.mo11959a(c4940cM11912a);
        }
        if (c5004afMo11957a != null && c5004af == null) {
            C4955c.m12084a(c5004afMo11957a.m12571g());
        }
        if (c5002ad == null && c5004af == null) {
            return new C5004af.a().m12585a(aVar.mo12145a()).m12584a(EnumC5000ab.HTTP_1_1).m12582a(504).m12590a("Unsatisfiable Request (only-if-cached)").m12587a(C4955c.f15668d).m12583a(-1L).m12593b(System.currentTimeMillis()).m12592a();
        }
        if (c5002ad == null) {
            return c5004af.m12572h().m12594b(m11897a(c5004af)).m12592a();
        }
        try {
            C5004af c5004afMo12146a = aVar.mo12146a(c5002ad);
            if (c5004afMo12146a == null && c5004afMo11957a != null) {
            }
            if (c5004af != null) {
                if (c5004afMo12146a.m12567c() == 304) {
                    C5004af.a aVarM12572h = c5004af.m12572h();
                    C5029u c5029uM12570f = c5004af.m12570f();
                    C5029u c5029uM12570f2 = c5004afMo12146a.m12570f();
                    C5029u.a aVar2 = new C5029u.a();
                    int iM12818a = c5029uM12570f.m12818a();
                    for (int i = 0; i < iM12818a; i++) {
                        String strM12819a = c5029uM12570f.m12819a(i);
                        String strM12822b = c5029uM12570f.m12822b(i);
                        if ((!"Warning".equalsIgnoreCase(strM12819a) || !strM12822b.startsWith("1")) && (m11900b(strM12819a) || !m11899a(strM12819a) || c5029uM12570f2.m12820a(strM12819a) == null)) {
                            AbstractC4937a.f15492a.mo11894a(aVar2, strM12819a, strM12822b);
                        }
                    }
                    int iM12818a2 = c5029uM12570f2.m12818a();
                    for (int i2 = 0; i2 < iM12818a2; i2++) {
                        String strM12819a2 = c5029uM12570f2.m12819a(i2);
                        if (!m11900b(strM12819a2) && m11899a(strM12819a2)) {
                            AbstractC4937a.f15492a.mo11894a(aVar2, strM12819a2, c5029uM12570f2.m12822b(i2));
                        }
                    }
                    C5004af c5004afM12592a = aVarM12572h.m12589a(aVar2.m12832a()).m12583a(c5004afMo12146a.m12576l()).m12593b(c5004afMo12146a.m12577m()).m12594b(m11897a(c5004af)).m12586a(m11897a(c5004afMo12146a)).m12592a();
                    c5004afMo12146a.m12571g().close();
                    this.f15493a.mo11958a();
                    this.f15493a.mo11960a(c5004af, c5004afM12592a);
                    return c5004afM12592a;
                }
                C4955c.m12084a(c5004af.m12571g());
            }
            C5004af c5004afM12592a2 = c5004afMo12146a.m12572h().m12594b(m11897a(c5004af)).m12586a(m11897a(c5004afMo12146a)).m12592a();
            if (this.f15493a != null) {
                if (C4960e.m12138d(c5004afM12592a2) && C4940c.m11906a(c5004afM12592a2, c5002ad)) {
                    InterfaceC4939b interfaceC4939bMo11956a = this.f15493a.mo11956a(c5004afM12592a2);
                    if (interfaceC4939bMo11956a == null || (interfaceC5056vMo11905b = interfaceC4939bMo11956a.mo11905b()) == null) {
                        return c5004afM12592a2;
                    }
                    return c5004afM12592a2.m12572h().m12587a(new C4963h(c5004afM12592a2.m12565a("Content-Type"), c5004afM12592a2.m12571g().mo12159b(), C5048n.m13228a(new AnonymousClass1(c5004afM12592a2.m12571g().mo12160c(), interfaceC4939bMo11956a, C5048n.m13227a(interfaceC5056vMo11905b))))).m12592a();
                }
                if (C4961f.m12140a(c5002ad.m12520b())) {
                    try {
                        this.f15493a.mo11961b(c5002ad);
                    } catch (IOException unused) {
                    }
                }
            }
            return c5004afM12592a2;
        } finally {
            if (c5004afMo11957a != null) {
                C4955c.m12084a(c5004afMo11957a.m12571g());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5004af m11897a(C5004af c5004af) {
        return (c5004af == null || c5004af.m12571g() == null) ? c5004af : c5004af.m12572h().m12587a((AbstractC5005ag) null).m12592a();
    }

    /* JADX INFO: renamed from: a */
    private C5004af m11896a(InterfaceC4939b interfaceC4939b, C5004af c5004af) {
        InterfaceC5056v interfaceC5056vMo11905b;
        if (interfaceC4939b == null || (interfaceC5056vMo11905b = interfaceC4939b.mo11905b()) == null) {
            return c5004af;
        }
        return c5004af.m12572h().m12587a(new C4963h(c5004af.m12565a("Content-Type"), c5004af.m12571g().mo12159b(), C5048n.m13228a(new AnonymousClass1(c5004af.m12571g().mo12160c(), interfaceC4939b, C5048n.m13227a(interfaceC5056vMo11905b))))).m12592a();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.a$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceC5057w {

        /* JADX INFO: renamed from: a */
        boolean f15494a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5039e f15495b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC4939b f15496c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC5038d f15497d;

        public AnonymousClass1(InterfaceC5039e interfaceC5039e, InterfaceC4939b interfaceC4939b, InterfaceC5038d interfaceC5038d) {
            this.f15495b = interfaceC5039e;
            this.f15496c = interfaceC4939b;
            this.f15497d = interfaceC5038d;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            try {
                long jMo11903a_ = this.f15495b.mo11903a_(c5037c, j);
                if (jMo11903a_ == -1) {
                    if (!this.f15494a) {
                        this.f15494a = true;
                        this.f15497d.close();
                    }
                    return -1L;
                }
                c5037c.m13068a(this.f15497d.mo13094c(), c5037c.m13080b() - jMo11903a_, jMo11903a_);
                this.f15497d.mo13055A();
                return jMo11903a_;
            } catch (IOException e) {
                if (!this.f15494a) {
                    this.f15494a = true;
                    this.f15496c.mo11904a();
                }
                throw e;
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a */
        public final C5058x mo11902a() {
            return this.f15495b.mo11902a();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (!this.f15494a && !C4955c.m12090a(this, TimeUnit.MILLISECONDS)) {
                this.f15494a = true;
                this.f15496c.mo11904a();
            }
            this.f15495b.close();
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5029u m11898a(C5029u c5029u, C5029u c5029u2) {
        C5029u.a aVar = new C5029u.a();
        int iM12818a = c5029u.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            String strM12819a = c5029u.m12819a(i);
            String strM12822b = c5029u.m12822b(i);
            if ((!"Warning".equalsIgnoreCase(strM12819a) || !strM12822b.startsWith("1")) && (m11900b(strM12819a) || !m11899a(strM12819a) || c5029u2.m12820a(strM12819a) == null)) {
                AbstractC4937a.f15492a.mo11894a(aVar, strM12819a, strM12822b);
            }
        }
        int iM12818a2 = c5029u2.m12818a();
        for (int i2 = 0; i2 < iM12818a2; i2++) {
            String strM12819a2 = c5029u2.m12819a(i2);
            if (!m11900b(strM12819a2) && m11899a(strM12819a2)) {
                AbstractC4937a.f15492a.mo11894a(aVar, strM12819a2, c5029u2.m12822b(i2));
            }
        }
        return aVar.m12832a();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11899a(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m11900b(String str) {
        return Constants.Protocol.CONTENT_LENGTH.equalsIgnoreCase(str) || Constants.Protocol.CONTENT_ENCODING.equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }
}
