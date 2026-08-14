package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5027s extends AbstractC5003ae {

    /* JADX INFO: renamed from: a */
    private static final C5032x f16438a = C5032x.m12925a("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: b */
    private final List<String> f16439b;

    /* JADX INFO: renamed from: c */
    private final List<String> f16440c;

    public C5027s(List<String> list, List<String> list2) {
        this.f16439b = C4955c.m12078a(list);
        this.f16440c = C4955c.m12078a(list2);
    }

    /* JADX INFO: renamed from: c */
    private int m12793c() {
        return this.f16439b.size();
    }

    /* JADX INFO: renamed from: a */
    private String m12791a(int i) {
        return this.f16439b.get(i);
    }

    /* JADX INFO: renamed from: c */
    private String m12794c(int i) {
        return this.f16440c.get(i);
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: a */
    public final C5032x mo12553a() {
        return f16438a;
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: b */
    public final long mo12555b() {
        return m12790a((InterfaceC5038d) null, true);
    }

    @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
    /* JADX INFO: renamed from: a */
    public final void mo12554a(InterfaceC5038d interfaceC5038d) {
        m12790a(interfaceC5038d, false);
    }

    /* JADX INFO: renamed from: a */
    private long m12790a(InterfaceC5038d interfaceC5038d, boolean z) {
        C5037c c5037cMo13094c;
        if (z) {
            c5037cMo13094c = new C5037c();
        } else {
            c5037cMo13094c = interfaceC5038d.mo13094c();
        }
        int size = this.f16439b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                c5037cMo13094c.mo13125l(38);
            }
            c5037cMo13094c.mo13085b(this.f16439b.get(i));
            c5037cMo13094c.mo13125l(61);
            c5037cMo13094c.mo13085b(this.f16440c.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jM13080b = c5037cMo13094c.m13080b();
        c5037cMo13094c.m13146z();
        return jM13080b;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.s$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List<String> f16441a;

        /* JADX INFO: renamed from: b */
        private final List<String> f16442b;

        /* JADX INFO: renamed from: c */
        private final Charset f16443c;

        public a() {
            this(null);
        }

        private a(Charset charset) {
            this.f16441a = new ArrayList();
            this.f16442b = new ArrayList();
            this.f16443c = charset;
        }

        /* JADX INFO: renamed from: a */
        private a m12796a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.f16441a.add(C5030v.m12844a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, this.f16443c));
            this.f16442b.add(C5030v.m12844a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, this.f16443c));
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12798b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.f16441a.add(C5030v.m12844a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, this.f16443c));
            this.f16442b.add(C5030v.m12844a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, this.f16443c));
            return this;
        }

        /* JADX INFO: renamed from: a */
        private C5027s m12797a() {
            return new C5027s(this.f16441a, this.f16442b);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m12792b(int i) {
        return C5030v.m12846a(this.f16439b.get(i), true);
    }

    /* JADX INFO: renamed from: d */
    private String m12795d(int i) {
        return C5030v.m12846a(this.f16440c.get(i), true);
    }
}
