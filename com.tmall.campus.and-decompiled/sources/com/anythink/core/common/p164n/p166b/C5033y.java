package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.text.Typography;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5033y extends AbstractC5003ae {

    /* JADX INFO: renamed from: a */
    public static final C5032x f16488a = C5032x.m12925a("multipart/mixed");

    /* JADX INFO: renamed from: b */
    public static final C5032x f16489b = C5032x.m12925a("multipart/alternative");

    /* JADX INFO: renamed from: c */
    public static final C5032x f16490c = C5032x.m12925a("multipart/digest");

    /* JADX INFO: renamed from: d */
    public static final C5032x f16491d = C5032x.m12925a("multipart/parallel");

    /* JADX INFO: renamed from: e */
    public static final C5032x f16492e = C5032x.m12925a("multipart/form-data");

    /* JADX INFO: renamed from: f */
    private static final byte[] f16493f = {58, 32};

    /* JADX INFO: renamed from: g */
    private static final byte[] f16494g = {13, 10};

    /* JADX INFO: renamed from: h */
    private static final byte[] f16495h = {45, 45};

    /* JADX INFO: renamed from: i */
    private final C5040f f16496i;

    /* JADX INFO: renamed from: j */
    private final C5032x f16497j;

    /* JADX INFO: renamed from: k */
    private final C5032x f16498k;

    /* JADX INFO: renamed from: l */
    private final List<b> f16499l;

    /* JADX INFO: renamed from: m */
    private long f16500m = -1;

    public C5033y(C5040f c5040f, C5032x c5032x, List<b> list) {
        this.f16496i = c5040f;
        this.f16497j = c5032x;
        this.f16498k = C5032x.m12925a(c5032x + "; boundary=" + c5040f.mo13181a());
        this.f16499l = C4955c.m12078a(list);
    }

    /* JADX INFO: renamed from: c */
    private C5032x m12934c() {
        return this.f16497j;
    }

    /* JADX INFO: renamed from: d */
    private String m12935d() {
        return this.f16496i.mo13181a();
    }

    /* JADX INFO: renamed from: e */
    private int m12936e() {
        return this.f16499l.size();
    }

    /* JADX INFO: renamed from: f */
    private List<b> m12937f() {
        return this.f16499l;
    }

    /* JADX INFO: renamed from: a */
    private b m12932a(int i) {
        return this.f16499l.get(i);
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: a */
    public final C5032x mo12553a() {
        return this.f16498k;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: b */
    public final long mo12555b() {
        long j = this.f16500m;
        if (j != -1) {
            return j;
        }
        long jM12931a = m12931a((InterfaceC5038d) null, true);
        this.f16500m = jM12931a;
        return jM12931a;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: a */
    public final void mo12554a(InterfaceC5038d interfaceC5038d) {
        m12931a(interfaceC5038d, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private long m12931a(InterfaceC5038d interfaceC5038d, boolean z) {
        C5037c c5037c;
        if (z) {
            interfaceC5038d = new C5037c();
            c5037c = interfaceC5038d;
        } else {
            c5037c = 0;
        }
        int size = this.f16499l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            b bVar = this.f16499l.get(i);
            C5029u c5029u = bVar.f16504a;
            AbstractC5003ae abstractC5003ae = bVar.f16505b;
            interfaceC5038d.mo13101d(f16495h);
            interfaceC5038d.mo13100d(this.f16496i);
            interfaceC5038d.mo13101d(f16494g);
            if (c5029u != null) {
                int iM12818a = c5029u.m12818a();
                for (int i2 = 0; i2 < iM12818a; i2++) {
                    interfaceC5038d.mo13085b(c5029u.m12819a(i2)).mo13101d(f16493f).mo13085b(c5029u.m12822b(i2)).mo13101d(f16494g);
                }
            }
            C5032x c5032xMo12553a = abstractC5003ae.mo12553a();
            if (c5032xMo12553a != null) {
                interfaceC5038d.mo13085b("Content-Type: ").mo13085b(c5032xMo12553a.toString()).mo13101d(f16494g);
            }
            long jMo12555b = abstractC5003ae.mo12555b();
            if (jMo12555b != -1) {
                interfaceC5038d.mo13085b("Content-Length: ").mo13132o(jMo12555b).mo13101d(f16494g);
            } else if (z) {
                c5037c.m13146z();
                return -1L;
            }
            byte[] bArr = f16494g;
            interfaceC5038d.mo13101d(bArr);
            if (z) {
                j += jMo12555b;
            } else {
                abstractC5003ae.mo12554a(interfaceC5038d);
            }
            interfaceC5038d.mo13101d(bArr);
        }
        byte[] bArr2 = f16495h;
        interfaceC5038d.mo13101d(bArr2);
        interfaceC5038d.mo13100d(this.f16496i);
        interfaceC5038d.mo13101d(bArr2);
        interfaceC5038d.mo13101d(f16494g);
        if (!z) {
            return j;
        }
        long jM13080b = j + c5037c.m13080b();
        c5037c.m13146z();
        return jM13080b;
    }

    /* JADX INFO: renamed from: a */
    public static void m12933a(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append(Typography.quote);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.y$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        final C5029u f16504a;

        /* JADX INFO: renamed from: b */
        final AbstractC5003ae f16505b;

        /* JADX INFO: renamed from: a */
        private static b m12946a(AbstractC5003ae abstractC5003ae) {
            return m12947a((C5029u) null, abstractC5003ae);
        }

        /* JADX INFO: renamed from: a */
        public static b m12947a(C5029u c5029u, AbstractC5003ae abstractC5003ae) {
            if (abstractC5003ae == null) {
                throw new NullPointerException("body == null");
            }
            if (c5029u != null && c5029u.m12820a("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (c5029u != null && c5029u.m12820a(Constants.Protocol.CONTENT_LENGTH) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new b(c5029u, abstractC5003ae);
        }

        /* JADX INFO: renamed from: a */
        public static b m12949a(String str, String str2, AbstractC5003ae abstractC5003ae) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            C5033y.m12933a(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                C5033y.m12933a(sb, str2);
            }
            return m12947a(new C5029u.a().m12834b("Content-Disposition", sb.toString()).m12832a(), abstractC5003ae);
        }

        private b(C5029u c5029u, AbstractC5003ae abstractC5003ae) {
            this.f16504a = c5029u;
            this.f16505b = abstractC5003ae;
        }

        /* JADX INFO: renamed from: a */
        private C5029u m12945a() {
            return this.f16504a;
        }

        /* JADX INFO: renamed from: b */
        private AbstractC5003ae m12950b() {
            return this.f16505b;
        }

        /* JADX INFO: renamed from: a */
        private static b m12948a(String str, String str2) {
            return m12949a(str, null, AbstractC5003ae.m12549a((C5032x) null, str2.getBytes(StandardCharsets.UTF_8)));
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.y$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C5040f f16501a;

        /* JADX INFO: renamed from: b */
        private C5032x f16502b;

        /* JADX INFO: renamed from: c */
        private final List<b> f16503c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        private a(String str) {
            this.f16502b = C5033y.f16488a;
            this.f16503c = new ArrayList();
            this.f16501a = C5040f.m13154a(str);
        }

        /* JADX INFO: renamed from: a */
        private a m12940a(C5032x c5032x) {
            if (c5032x == null) {
                throw new NullPointerException("type == null");
            }
            if (!c5032x.m12929a().equals("multipart")) {
                throw new IllegalArgumentException("multipart != ".concat(String.valueOf(c5032x)));
            }
            this.f16502b = c5032x;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12939a(C5029u c5029u, AbstractC5003ae abstractC5003ae) {
            return m12941a(b.m12947a(c5029u, abstractC5003ae));
        }

        /* JADX INFO: renamed from: a */
        private a m12943a(String str, String str2, AbstractC5003ae abstractC5003ae) {
            return m12941a(b.m12949a(str, str2, abstractC5003ae));
        }

        /* JADX INFO: renamed from: a */
        private a m12941a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f16503c.add(bVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private C5033y m12944a() {
            if (this.f16503c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C5033y(this.f16501a, this.f16502b, this.f16503c);
        }

        /* JADX INFO: renamed from: a */
        private a m12938a(AbstractC5003ae abstractC5003ae) {
            return m12941a(b.m12947a((C5029u) null, abstractC5003ae));
        }

        /* JADX INFO: renamed from: a */
        private a m12942a(String str, String str2) {
            return m12941a(b.m12949a(str, null, AbstractC5003ae.m12549a((C5032x) null, str2.getBytes(StandardCharsets.UTF_8))));
        }
    }
}
