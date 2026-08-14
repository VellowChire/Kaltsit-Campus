package com.anythink.core.common.p157m.p158a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4862f {

    /* JADX INFO: renamed from: k */
    private static final long f14888k = 30000;

    /* JADX INFO: renamed from: l */
    private static final long f14889l = 30000;

    /* JADX INFO: renamed from: m */
    private static final long f14890m = 30000;

    /* JADX INFO: renamed from: n */
    private static final TimeUnit f14891n = TimeUnit.MILLISECONDS;

    /* JADX INFO: renamed from: a */
    public long f14892a;

    /* JADX INFO: renamed from: b */
    public TimeUnit f14893b;

    /* JADX INFO: renamed from: c */
    public long f14894c;

    /* JADX INFO: renamed from: d */
    public TimeUnit f14895d;

    /* JADX INFO: renamed from: e */
    public long f14896e;

    /* JADX INFO: renamed from: f */
    public TimeUnit f14897f;

    /* JADX INFO: renamed from: g */
    public ExecutorService f14898g;

    /* JADX INFO: renamed from: h */
    public final List<InterfaceC4861e> f14899h;

    /* JADX INFO: renamed from: i */
    public InterfaceC4860d f14900i;

    /* JADX INFO: renamed from: j */
    public int f14901j;

    public /* synthetic */ C4862f(byte b) {
        this();
    }

    private C4862f() {
        this.f14899h = new ArrayList();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.a.f$a */
    public static class a {

        /* JADX INFO: renamed from: h */
        private ExecutorService f14909h;

        /* JADX INFO: renamed from: i */
        private InterfaceC4860d f14910i;

        /* JADX INFO: renamed from: j */
        private int f14911j;

        /* JADX INFO: renamed from: b */
        private long f14903b = 30000;

        /* JADX INFO: renamed from: c */
        private TimeUnit f14904c = C4862f.f14891n;

        /* JADX INFO: renamed from: d */
        private long f14905d = 30000;

        /* JADX INFO: renamed from: e */
        private TimeUnit f14906e = C4862f.f14891n;

        /* JADX INFO: renamed from: f */
        private long f14907f = 30000;

        /* JADX INFO: renamed from: g */
        private TimeUnit f14908g = C4862f.f14891n;

        /* JADX INFO: renamed from: a */
        final List<InterfaceC4861e> f14902a = new ArrayList();

        /* JADX INFO: renamed from: a */
        public final a m11581a(ExecutorService executorService) {
            this.f14909h = executorService;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11582a(TimeUnit timeUnit) {
            this.f14903b = 60000L;
            this.f14904c = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m11584b(TimeUnit timeUnit) {
            this.f14905d = 60000L;
            this.f14906e = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m11585c(TimeUnit timeUnit) {
            this.f14907f = 60000L;
            this.f14908g = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11580a(InterfaceC4860d interfaceC4860d) {
            this.f14910i = interfaceC4860d;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11579a(int i) {
            this.f14911j = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4862f m11583a() {
            C4862f c4862f = new C4862f((byte) 0);
            c4862f.f14896e = this.f14907f;
            c4862f.f14897f = this.f14908g;
            c4862f.f14894c = this.f14905d;
            c4862f.f14895d = this.f14906e;
            c4862f.f14892a = this.f14903b;
            c4862f.f14893b = this.f14904c;
            c4862f.f14898g = this.f14909h;
            c4862f.f14900i = this.f14910i;
            c4862f.f14901j = this.f14911j;
            if (!this.f14902a.isEmpty()) {
                c4862f.f14899h.addAll(new ArrayList(this.f14902a));
            }
            return c4862f;
        }
    }
}
