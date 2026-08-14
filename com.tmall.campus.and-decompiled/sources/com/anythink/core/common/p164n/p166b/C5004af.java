package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Closeable;
import java.io.EOFException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.af */
/* JADX INFO: loaded from: classes2.dex */
public final class C5004af implements Closeable {

    /* JADX INFO: renamed from: a */
    final C5002ad f16145a;

    /* JADX INFO: renamed from: b */
    final EnumC5000ab f16146b;

    /* JADX INFO: renamed from: c */
    final int f16147c;

    /* JADX INFO: renamed from: d */
    final String f16148d;

    /* JADX INFO: renamed from: e */
    final C5028t f16149e;

    /* JADX INFO: renamed from: f */
    final C5029u f16150f;

    /* JADX INFO: renamed from: g */
    final AbstractC5005ag f16151g;

    /* JADX INFO: renamed from: h */
    final C5004af f16152h;

    /* JADX INFO: renamed from: i */
    final C5004af f16153i;

    /* JADX INFO: renamed from: j */
    final C5004af f16154j;

    /* JADX INFO: renamed from: k */
    final long f16155k;

    /* JADX INFO: renamed from: l */
    final long f16156l;

    /* JADX INFO: renamed from: m */
    final C4947c f16157m;

    /* JADX INFO: renamed from: n */
    private volatile C5012d f16158n;

    public C5004af(a aVar) {
        this.f16145a = aVar.f16159a;
        this.f16146b = aVar.f16160b;
        this.f16147c = aVar.f16161c;
        this.f16148d = aVar.f16162d;
        this.f16149e = aVar.f16163e;
        this.f16150f = aVar.f16164f.m12832a();
        this.f16151g = aVar.f16165g;
        this.f16152h = aVar.f16166h;
        this.f16153i = aVar.f16167i;
        this.f16154j = aVar.f16168j;
        this.f16155k = aVar.f16169k;
        this.f16156l = aVar.f16170l;
        this.f16157m = aVar.f16171m;
    }

    /* JADX INFO: renamed from: a */
    public final C5002ad m12564a() {
        return this.f16145a;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC5000ab m12566b() {
        return this.f16146b;
    }

    /* JADX INFO: renamed from: c */
    public final int m12567c() {
        return this.f16147c;
    }

    /* JADX INFO: renamed from: n */
    private boolean m12559n() {
        int i = this.f16147c;
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: d */
    public final String m12568d() {
        return this.f16148d;
    }

    /* JADX INFO: renamed from: e */
    public final C5028t m12569e() {
        return this.f16149e;
    }

    /* JADX INFO: renamed from: b */
    private List<String> m12558b(String str) {
        return this.f16150f.m12823b(str);
    }

    /* JADX INFO: renamed from: a */
    private String m12557a(String str, String str2) {
        String strM12820a = this.f16150f.m12820a(str);
        return strM12820a != null ? strM12820a : str2;
    }

    /* JADX INFO: renamed from: f */
    public final C5029u m12570f() {
        return this.f16150f;
    }

    /* JADX INFO: renamed from: o */
    private C5029u m12560o() {
        C4947c c4947c = this.f16157m;
        if (c4947c == null) {
            throw new IllegalStateException("trailers not available");
        }
        return c4947c.m11980e();
    }

    /* JADX INFO: renamed from: a */
    private AbstractC5005ag m12556a(long j) throws EOFException {
        InterfaceC5039e interfaceC5039eMo13113h = this.f16151g.mo12160c().mo13113h();
        C5037c c5037c = new C5037c();
        interfaceC5039eMo13113h.mo13091b(j);
        c5037c.mo13074a(interfaceC5039eMo13113h, Math.min(j, interfaceC5039eMo13113h.mo13098d().m13080b()));
        return AbstractC5005ag.m12597a(this.f16151g.mo12158a(), c5037c.m13080b(), c5037c);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC5005ag m12571g() {
        return this.f16151g;
    }

    /* JADX INFO: renamed from: h */
    public final a m12572h() {
        return new a(this);
    }

    /* JADX INFO: renamed from: p */
    private boolean m12561p() {
        int i = this.f16147c;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final C5004af m12573i() {
        return this.f16152h;
    }

    /* JADX INFO: renamed from: q */
    private C5004af m12562q() {
        return this.f16153i;
    }

    /* JADX INFO: renamed from: j */
    public final C5004af m12574j() {
        return this.f16154j;
    }

    /* JADX INFO: renamed from: r */
    private List<C5016h> m12563r() {
        String str;
        int i = this.f16147c;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i == 407) {
            str = "Proxy-Authenticate";
        } else {
            return Collections.emptyList();
        }
        return C4960e.m12125a(this.f16150f, str);
    }

    /* JADX INFO: renamed from: k */
    public final C5012d m12575k() {
        C5012d c5012d = this.f16158n;
        if (c5012d != null) {
            return c5012d;
        }
        C5012d c5012dM12651a = C5012d.m12651a(this.f16150f);
        this.f16158n = c5012dM12651a;
        return c5012dM12651a;
    }

    /* JADX INFO: renamed from: l */
    public final long m12576l() {
        return this.f16155k;
    }

    /* JADX INFO: renamed from: m */
    public final long m12577m() {
        return this.f16156l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC5005ag abstractC5005ag = this.f16151g;
        if (abstractC5005ag == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC5005ag.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f16146b + ", code=" + this.f16147c + ", message=" + this.f16148d + ", url=" + this.f16145a.f16126a + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.af$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        C5002ad f16159a;

        /* JADX INFO: renamed from: b */
        EnumC5000ab f16160b;

        /* JADX INFO: renamed from: c */
        int f16161c;

        /* JADX INFO: renamed from: d */
        String f16162d;

        /* JADX INFO: renamed from: e */
        C5028t f16163e;

        /* JADX INFO: renamed from: f */
        C5029u.a f16164f;

        /* JADX INFO: renamed from: g */
        AbstractC5005ag f16165g;

        /* JADX INFO: renamed from: h */
        C5004af f16166h;

        /* JADX INFO: renamed from: i */
        C5004af f16167i;

        /* JADX INFO: renamed from: j */
        C5004af f16168j;

        /* JADX INFO: renamed from: k */
        long f16169k;

        /* JADX INFO: renamed from: l */
        long f16170l;

        /* JADX INFO: renamed from: m */
        C4947c f16171m;

        public a() {
            this.f16161c = -1;
            this.f16164f = new C5029u.a();
        }

        public a(C5004af c5004af) {
            this.f16161c = -1;
            this.f16159a = c5004af.f16145a;
            this.f16160b = c5004af.f16146b;
            this.f16161c = c5004af.f16147c;
            this.f16162d = c5004af.f16148d;
            this.f16163e = c5004af.f16149e;
            this.f16164f = c5004af.f16150f.m12821b();
            this.f16165g = c5004af.f16151g;
            this.f16166h = c5004af.f16152h;
            this.f16167i = c5004af.f16153i;
            this.f16168j = c5004af.f16154j;
            this.f16169k = c5004af.f16155k;
            this.f16170l = c5004af.f16156l;
            this.f16171m = c5004af.f16157m;
        }

        /* JADX INFO: renamed from: a */
        public final a m12585a(C5002ad c5002ad) {
            this.f16159a = c5002ad;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12584a(EnumC5000ab enumC5000ab) {
            this.f16160b = enumC5000ab;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12582a(int i) {
            this.f16161c = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12590a(String str) {
            this.f16162d = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12588a(C5028t c5028t) {
            this.f16163e = c5028t;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12591a(String str, String str2) {
            this.f16164f.m12837d(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12595b(String str, String str2) {
            this.f16164f.m12831a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12580b(String str) {
            this.f16164f.m12833b(str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12589a(C5029u c5029u) {
            this.f16164f = c5029u.m12821b();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12587a(AbstractC5005ag abstractC5005ag) {
            this.f16165g = abstractC5005ag;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12586a(C5004af c5004af) {
            if (c5004af != null) {
                m12579a("networkResponse", c5004af);
            }
            this.f16166h = c5004af;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12594b(C5004af c5004af) {
            if (c5004af != null) {
                m12579a("cacheResponse", c5004af);
            }
            this.f16167i = c5004af;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private static void m12579a(String str, C5004af c5004af) {
            if (c5004af.f16151g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (c5004af.f16152h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (c5004af.f16153i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (c5004af.f16154j == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        /* JADX INFO: renamed from: d */
        private static void m12581d(C5004af c5004af) {
            if (c5004af.f16151g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* JADX INFO: renamed from: a */
        public final a m12583a(long j) {
            this.f16169k = j;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12593b(long j) {
            this.f16170l = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private void m12578a(C4947c c4947c) {
            this.f16171m = c4947c;
        }

        /* JADX INFO: renamed from: a */
        public final C5004af m12592a() {
            if (this.f16159a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f16160b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f16161c < 0) {
                throw new IllegalStateException("code < 0: " + this.f16161c);
            }
            if (this.f16162d == null) {
                throw new IllegalStateException("message == null");
            }
            return new C5004af(this);
        }

        /* JADX INFO: renamed from: c */
        public final a m12596c(C5004af c5004af) {
            if (c5004af == null || c5004af.f16151g == null) {
                this.f16168j = c5004af;
                return this;
            }
            throw new IllegalArgumentException("priorResponse.body != null");
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m12565a(String str) {
        String strM12820a = this.f16150f.m12820a(str);
        if (strM12820a != null) {
            return strM12820a;
        }
        return null;
    }
}
