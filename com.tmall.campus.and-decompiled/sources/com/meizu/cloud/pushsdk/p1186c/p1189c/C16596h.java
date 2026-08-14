package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1193g.C16609b;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16612e;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16596h extends AbstractC16598j {

    /* JADX INFO: renamed from: a */
    public static final C16595g f61763a = C16595g.m72628a("multipart/mixed");

    /* JADX INFO: renamed from: b */
    public static final C16595g f61764b = C16595g.m72628a("multipart/alternative");

    /* JADX INFO: renamed from: c */
    public static final C16595g f61765c = C16595g.m72628a("multipart/digest");

    /* JADX INFO: renamed from: d */
    public static final C16595g f61766d = C16595g.m72628a("multipart/parallel");

    /* JADX INFO: renamed from: e */
    public static final C16595g f61767e = C16595g.m72628a("multipart/form-data");

    /* JADX INFO: renamed from: f */
    public static final byte[] f61768f = {58, 32};

    /* JADX INFO: renamed from: g */
    public static final byte[] f61769g = {13, 10};

    /* JADX INFO: renamed from: h */
    public static final byte[] f61770h = {45, 45};

    /* JADX INFO: renamed from: i */
    public final C16612e f61771i;

    /* JADX INFO: renamed from: j */
    public final C16595g f61772j;

    /* JADX INFO: renamed from: k */
    public final C16595g f61773k;

    /* JADX INFO: renamed from: l */
    public final List<b> f61774l;

    /* JADX INFO: renamed from: m */
    public long f61775m = -1;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C16612e f61776a;

        /* JADX INFO: renamed from: b */
        public C16595g f61777b;

        /* JADX INFO: renamed from: c */
        public final List<b> f61778c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.f61777b = C16596h.f61763a;
            this.f61778c = new ArrayList();
            this.f61776a = C16612e.m72738a(str);
        }

        /* JADX INFO: renamed from: a */
        public a m72632a(C16591c c16591c, AbstractC16598j abstractC16598j) {
            return m72634a(b.m72637a(c16591c, abstractC16598j));
        }

        /* JADX INFO: renamed from: a */
        public a m72633a(C16595g c16595g) {
            if (c16595g == null) {
                throw new NullPointerException("type == null");
            }
            if ("multipart".equals(c16595g.m72629a())) {
                this.f61777b = c16595g;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + c16595g);
        }

        /* JADX INFO: renamed from: a */
        public a m72634a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f61778c.add(bVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16596h m72635a() {
            if (this.f61778c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C16596h(this.f61776a, this.f61777b, this.f61778c);
        }
    }

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C16591c f61779a;

        /* JADX INFO: renamed from: b */
        public final AbstractC16598j f61780b;

        public b(C16591c c16591c, AbstractC16598j abstractC16598j) {
            this.f61779a = c16591c;
            this.f61780b = abstractC16598j;
        }

        /* JADX INFO: renamed from: a */
        public static b m72637a(C16591c c16591c, AbstractC16598j abstractC16598j) {
            if (abstractC16598j == null) {
                throw new NullPointerException("body == null");
            }
            if (c16591c != null && c16591c.m72565a("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (c16591c == null || c16591c.m72565a(Constants.Protocol.CONTENT_LENGTH) == null) {
                return new b(c16591c, abstractC16598j);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    public C16596h(C16612e c16612e, C16595g c16595g, List<b> list) {
        this.f61771i = c16612e;
        this.f61772j = c16595g;
        this.f61773k = C16595g.m72628a(c16595g + "; boundary=" + c16612e.m72743a());
        this.f61774l = C16601m.m72687a(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private long m72631a(InterfaceC16610c interfaceC16610c, boolean z) throws IOException {
        C16609b c16609b;
        if (z) {
            interfaceC16610c = new C16609b();
            c16609b = interfaceC16610c;
        } else {
            c16609b = 0;
        }
        int size = this.f61774l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            b bVar = this.f61774l.get(i);
            C16591c c16591c = bVar.f61779a;
            AbstractC16598j abstractC16598j = bVar.f61780b;
            interfaceC16610c.mo72723c(f61770h);
            interfaceC16610c.mo72719b(this.f61771i);
            interfaceC16610c.mo72723c(f61769g);
            if (c16591c != null) {
                int iM72563a = c16591c.m72563a();
                for (int i2 = 0; i2 < iM72563a; i2++) {
                    interfaceC16610c.mo72720b(c16591c.m72564a(i2)).mo72723c(f61768f).mo72720b(c16591c.m72566b(i2)).mo72723c(f61769g);
                }
            }
            C16595g c16595gMo72555a = abstractC16598j.mo72555a();
            if (c16595gMo72555a != null) {
                interfaceC16610c.mo72720b("Content-Type: ").mo72720b(c16595gMo72555a.toString()).mo72723c(f61769g);
            }
            long jMo72557b = abstractC16598j.mo72557b();
            if (jMo72557b != -1) {
                interfaceC16610c.mo72720b("Content-Length: ").mo72730e(jMo72557b).mo72723c(f61769g);
            } else if (z) {
                c16609b.m72735j();
                return -1L;
            }
            byte[] bArr = f61769g;
            interfaceC16610c.mo72723c(bArr);
            if (z) {
                j += jMo72557b;
            } else {
                abstractC16598j.mo72556a(interfaceC16610c);
            }
            interfaceC16610c.mo72723c(bArr);
        }
        byte[] bArr2 = f61770h;
        interfaceC16610c.mo72723c(bArr2);
        interfaceC16610c.mo72719b(this.f61771i);
        interfaceC16610c.mo72723c(bArr2);
        interfaceC16610c.mo72723c(f61769g);
        if (!z) {
            return j;
        }
        long jM72705a = j + c16609b.m72705a();
        c16609b.m72735j();
        return jM72705a;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public C16595g mo72555a() {
        return this.f61773k;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: a */
    public void mo72556a(InterfaceC16610c interfaceC16610c) throws IOException {
        m72631a(interfaceC16610c, false);
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
    /* JADX INFO: renamed from: b */
    public long mo72557b() throws IOException {
        long j = this.f61775m;
        if (j != -1) {
            return j;
        }
        long jM72631a = m72631a((InterfaceC16610c) null, true);
        this.f61775m = jM72631a;
        return jM72631a;
    }
}
