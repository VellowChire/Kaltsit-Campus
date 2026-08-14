package com.anythink.core.common.p157m.p158a.p159a;

import com.anythink.core.common.p157m.p158a.C4862f;
import com.anythink.core.common.p157m.p158a.InterfaceC4860d;
import com.anythink.core.common.p164n.p166b.C5019k;
import com.anythink.core.common.p164n.p166b.C5024p;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.InterfaceC5025q;
import java.net.InetAddress;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4855d {

    /* JADX INFO: renamed from: a */
    private static final String f14877a = "d";

    /* JADX INFO: renamed from: b */
    private static volatile C4855d f14878b;

    /* JADX INFO: renamed from: c */
    private volatile C5034z f14879c;

    /* JADX INFO: renamed from: d */
    private volatile C5034z f14880d;

    /* JADX INFO: renamed from: e */
    private final C5019k f14881e = new C5019k(10, TimeUnit.MINUTES);

    private C4855d() {
    }

    /* JADX INFO: renamed from: a */
    public static C4855d m11565a() {
        if (f14878b == null) {
            synchronized (C4855d.class) {
                try {
                    if (f14878b == null) {
                        f14878b = new C4855d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14878b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C5034z m11566a(C4862f c4862f) {
        C5034z c5034z;
        try {
            InterfaceC4860d interfaceC4860d = c4862f.f14900i;
            if (interfaceC4860d != null) {
                if (this.f14880d == null) {
                    this.f14880d = new C5034z.a().m13015c(c4862f.f14894c, c4862f.f14895d).m13014b(c4862f.f14892a, c4862f.f14893b).m13007a(c4862f.f14896e, c4862f.f14897f).m13008a(this.f14881e).m13009a(new C5024p(c4862f.f14898g)).m13010a(new a(interfaceC4860d)).m13013a();
                } else {
                    this.f14880d = this.f14880d.m12979t().m13010a(new a(interfaceC4860d)).m13013a();
                }
                c5034z = this.f14880d;
            } else {
                c5034z = null;
            }
            if (c5034z == null) {
                if (this.f14879c == null) {
                    this.f14879c = new C5034z.a().m13015c(c4862f.f14894c, c4862f.f14895d).m13014b(c4862f.f14892a, c4862f.f14893b).m13007a(c4862f.f14896e, c4862f.f14897f).m13008a(this.f14881e).m13009a(new C5024p(c4862f.f14898g)).m13013a();
                }
                c5034z = this.f14879c;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c5034z;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.a.a.d$a */
    public static class a implements InterfaceC5025q {

        /* JADX INFO: renamed from: b */
        private final InterfaceC4860d f14882b;

        public a(InterfaceC4860d interfaceC4860d) {
            this.f14882b = interfaceC4860d;
        }

        @Override // com.anythink.core.common.p164n.p166b.InterfaceC5025q
        /* JADX INFO: renamed from: a */
        public final List<InetAddress> mo11567a(String str) {
            InterfaceC4860d interfaceC4860d = this.f14882b;
            return interfaceC4860d != null ? interfaceC4860d.mo11555a(str) : InterfaceC5025q.f16435a.mo11567a(str);
        }
    }
}
