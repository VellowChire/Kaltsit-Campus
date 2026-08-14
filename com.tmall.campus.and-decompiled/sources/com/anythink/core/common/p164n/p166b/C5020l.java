package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5020l {

    /* JADX INFO: renamed from: a */
    public static final C5020l f16390a;

    /* JADX INFO: renamed from: b */
    public static final C5020l f16391b;

    /* JADX INFO: renamed from: c */
    public static final C5020l f16392c;

    /* JADX INFO: renamed from: d */
    public static final C5020l f16393d;

    /* JADX INFO: renamed from: i */
    private static final C5017i[] f16394i;

    /* JADX INFO: renamed from: j */
    private static final C5017i[] f16395j;

    /* JADX INFO: renamed from: e */
    final boolean f16396e;

    /* JADX INFO: renamed from: f */
    final boolean f16397f;

    /* JADX INFO: renamed from: g */
    final String[] f16398g;

    /* JADX INFO: renamed from: h */
    final String[] f16399h;

    static {
        C5017i c5017i = C5017i.f16358bl;
        C5017i c5017i2 = C5017i.f16359bm;
        C5017i c5017i3 = C5017i.f16360bn;
        C5017i c5017i4 = C5017i.f16317aX;
        C5017i c5017i5 = C5017i.f16348bb;
        C5017i c5017i6 = C5017i.f16318aY;
        C5017i c5017i7 = C5017i.f16349bc;
        C5017i c5017i8 = C5017i.f16355bi;
        C5017i c5017i9 = C5017i.f16354bh;
        C5017i[] c5017iArr = {c5017i, c5017i2, c5017i3, c5017i4, c5017i5, c5017i6, c5017i7, c5017i8, c5017i9};
        f16394i = c5017iArr;
        C5017i[] c5017iArr2 = {c5017i, c5017i2, c5017i3, c5017i4, c5017i5, c5017i6, c5017i7, c5017i8, c5017i9, C5017i.f16302aI, C5017i.f16303aJ, C5017i.f16326ag, C5017i.f16327ah, C5017i.f16271E, C5017i.f16275I, C5017i.f16370i};
        f16395j = c5017iArr2;
        a aVarM12710a = new a(true).m12710a(c5017iArr);
        EnumC5007ai enumC5007ai = EnumC5007ai.TLS_1_3;
        EnumC5007ai enumC5007ai2 = EnumC5007ai.TLS_1_2;
        f16390a = aVarM12710a.m12709a(enumC5007ai, enumC5007ai2).m12708a().m12713b();
        f16391b = new a(true).m12710a(c5017iArr2).m12709a(enumC5007ai, enumC5007ai2).m12708a().m12713b();
        f16392c = new a(true).m12710a(c5017iArr2).m12709a(enumC5007ai, enumC5007ai2, EnumC5007ai.TLS_1_1, EnumC5007ai.TLS_1_0).m12708a().m12713b();
        f16393d = new a(false).m12713b();
    }

    public C5020l(a aVar) {
        this.f16396e = aVar.f16400a;
        this.f16398g = aVar.f16401b;
        this.f16399h = aVar.f16402c;
        this.f16397f = aVar.f16403d;
    }

    /* JADX INFO: renamed from: b */
    private boolean m12701b() {
        return this.f16396e;
    }

    /* JADX INFO: renamed from: c */
    private List<C5017i> m12702c() {
        String[] strArr = this.f16398g;
        if (strArr != null) {
            return C5017i.m12692a(strArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private List<EnumC5007ai> m12703d() {
        String[] strArr = this.f16399h;
        if (strArr != null) {
            return EnumC5007ai.m12612a(strArr);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12704a() {
        return this.f16397f;
    }

    /* JADX INFO: renamed from: b */
    private C5020l m12700b(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.f16398g != null) {
            enabledCipherSuites = C4955c.m12093a(C5017i.f16293a, sSLSocket.getEnabledCipherSuites(), this.f16398g);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f16399h != null) {
            enabledProtocols = C4955c.m12093a(C4955c.f15671g, sSLSocket.getEnabledProtocols(), this.f16399h);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iM12070a = C4955c.m12070a(C5017i.f16293a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iM12070a != -1) {
            enabledCipherSuites = C4955c.m12094a(enabledCipherSuites, supportedCipherSuites[iM12070a]);
        }
        return new a(this).m12711a(enabledCipherSuites).m12712b(enabledProtocols).m12713b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12705a(SSLSocket sSLSocket) {
        if (!this.f16396e) {
            return false;
        }
        String[] strArr = this.f16399h;
        if (strArr != null && !C4955c.m12098b(C4955c.f15671g, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f16398g;
        return strArr2 == null || C4955c.m12098b(C5017i.f16293a, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5020l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C5020l c5020l = (C5020l) obj;
        boolean z = this.f16396e;
        if (z != c5020l.f16396e) {
            return false;
        }
        return !z || (Arrays.equals(this.f16398g, c5020l.f16398g) && Arrays.equals(this.f16399h, c5020l.f16399h) && this.f16397f == c5020l.f16397f);
    }

    public final int hashCode() {
        if (this.f16396e) {
            return ((((Arrays.hashCode(this.f16398g) + 527) * 31) + Arrays.hashCode(this.f16399h)) * 31) + (!this.f16397f ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        if (!this.f16396e) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        String[] strArr = this.f16398g;
        sb.append(Objects.toString(strArr != null ? C5017i.m12692a(strArr) : null, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.f16399h;
        sb.append(Objects.toString(strArr2 != null ? EnumC5007ai.m12612a(strArr2) : null, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        sb.append(this.f16397f);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.l$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        boolean f16400a;

        /* JADX INFO: renamed from: b */
        String[] f16401b;

        /* JADX INFO: renamed from: c */
        String[] f16402c;

        /* JADX INFO: renamed from: d */
        boolean f16403d;

        public a(boolean z) {
            this.f16400a = z;
        }

        public a(C5020l c5020l) {
            this.f16400a = c5020l.f16396e;
            this.f16401b = c5020l.f16398g;
            this.f16402c = c5020l.f16399h;
            this.f16403d = c5020l.f16397f;
        }

        /* JADX INFO: renamed from: c */
        private a m12706c() {
            if (!this.f16400a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            this.f16401b = null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12710a(C5017i... c5017iArr) {
            if (!this.f16400a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[c5017iArr.length];
            for (int i = 0; i < c5017iArr.length; i++) {
                strArr[i] = c5017iArr[i].f16388bq;
            }
            return m12711a(strArr);
        }

        /* JADX INFO: renamed from: a */
        public final a m12711a(String... strArr) {
            if (!this.f16400a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f16401b = (String[]) strArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: d */
        private a m12707d() {
            if (!this.f16400a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            this.f16402c = null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12709a(EnumC5007ai... enumC5007aiArr) {
            if (!this.f16400a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[enumC5007aiArr.length];
            for (int i = 0; i < enumC5007aiArr.length; i++) {
                strArr[i] = enumC5007aiArr[i].f16189f;
            }
            return m12712b(strArr);
        }

        /* JADX INFO: renamed from: b */
        public final a m12712b(String... strArr) {
            if (!this.f16400a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f16402c = (String[]) strArr.clone();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12708a() {
            if (!this.f16400a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.f16403d = true;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C5020l m12713b() {
            return new C5020l(this);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12699a(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.f16398g != null) {
            enabledCipherSuites = C4955c.m12093a(C5017i.f16293a, sSLSocket.getEnabledCipherSuites(), this.f16398g);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f16399h != null) {
            enabledProtocols = C4955c.m12093a(C4955c.f15671g, sSLSocket.getEnabledProtocols(), this.f16399h);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iM12070a = C4955c.m12070a(C5017i.f16293a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iM12070a != -1) {
            enabledCipherSuites = C4955c.m12094a(enabledCipherSuites, supportedCipherSuites[iM12070a]);
        }
        C5020l c5020lM12713b = new a(this).m12711a(enabledCipherSuites).m12712b(enabledProtocols).m12713b();
        String[] strArr = c5020lM12713b.f16399h;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = c5020lM12713b.f16398g;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }
}
