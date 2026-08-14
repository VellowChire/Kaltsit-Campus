package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c;
import com.anythink.core.common.p164n.p179c.C5040f;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5015g {

    /* JADX INFO: renamed from: a */
    public static final C5015g f16256a = new a().m12683a();

    /* JADX INFO: renamed from: b */
    private final Set<b> f16257b;

    /* JADX INFO: renamed from: c */
    private final AbstractC4991c f16258c;

    public C5015g(Set<b> set, AbstractC4991c abstractC4991c) {
        this.f16257b = set;
        this.f16258c = abstractC4991c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5015g)) {
            return false;
        }
        C5015g c5015g = (C5015g) obj;
        return Objects.equals(this.f16258c, c5015g.f16258c) && this.f16257b.equals(c5015g.f16257b);
    }

    public final int hashCode() {
        return (Objects.hashCode(this.f16258c) * 31) + this.f16257b.hashCode();
    }

    /* JADX INFO: renamed from: a */
    private void m12678a(String str, Certificate... certificateArr) {
        m12681a(str, Arrays.asList(certificateArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private List<b> m12677a(String str) {
        List<b> listEmptyList = Collections.emptyList();
        for (b bVar : this.f16257b) {
            if (bVar.f16261a.startsWith("*.")) {
                int iIndexOf = str.indexOf(46);
                if ((str.length() - iIndexOf) - 1 == bVar.f16262b.length()) {
                    String str2 = bVar.f16262b;
                    if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                        if (listEmptyList.isEmpty()) {
                            listEmptyList = new ArrayList<>();
                        }
                        listEmptyList.add(bVar);
                    }
                }
            } else if (str.equals(bVar.f16262b)) {
                if (listEmptyList.isEmpty()) {
                }
                listEmptyList.add(bVar);
            }
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: a */
    public final C5015g m12680a(AbstractC4991c abstractC4991c) {
        return Objects.equals(this.f16258c, abstractC4991c) ? this : new C5015g(this.f16257b, abstractC4991c);
    }

    /* JADX INFO: renamed from: a */
    public static String m12676a(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + m12679b((X509Certificate) certificate).mo13190b();
    }

    /* JADX INFO: renamed from: a */
    private static C5040f m12675a(X509Certificate x509Certificate) {
        return C5040f.m13158a(x509Certificate.getPublicKey().getEncoded()).mo13193d();
    }

    /* JADX INFO: renamed from: b */
    private static C5040f m12679b(X509Certificate x509Certificate) {
        return C5040f.m13158a(x509Certificate.getPublicKey().getEncoded()).mo13194e();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.g$b */
    public static final class b {

        /* JADX INFO: renamed from: e */
        private static final String f16260e = "*.";

        /* JADX INFO: renamed from: a */
        final String f16261a;

        /* JADX INFO: renamed from: b */
        final String f16262b;

        /* JADX INFO: renamed from: c */
        final String f16263c;

        /* JADX INFO: renamed from: d */
        final C5040f f16264d;

        public b(String str, String str2) {
            String str3;
            this.f16261a = str;
            if (str.startsWith(f16260e)) {
                str3 = C5030v.m12855d("http://" + str.substring(2)).f16463m;
            } else {
                str3 = C5030v.m12855d("http://".concat(str)).f16463m;
            }
            this.f16262b = str3;
            if (str2.startsWith("sha1/")) {
                this.f16263c = "sha1/";
                this.f16264d = C5040f.m13163b(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f16263c = "sha256/";
                this.f16264d = C5040f.m13163b(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
            }
            if (this.f16264d == null) {
                throw new IllegalArgumentException("pins must be base64: ".concat(str2));
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m12684a(String str) {
            if (this.f16261a.startsWith(f16260e)) {
                int iIndexOf = str.indexOf(46);
                if ((str.length() - iIndexOf) - 1 != this.f16262b.length()) {
                    return false;
                }
                String str2 = this.f16262b;
                return str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length());
            }
            return str.equals(this.f16262b);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f16261a.equals(bVar.f16261a) && this.f16263c.equals(bVar.f16263c) && this.f16264d.equals(bVar.f16264d);
        }

        public final int hashCode() {
            return ((((this.f16261a.hashCode() + 527) * 31) + this.f16263c.hashCode()) * 31) + this.f16264d.hashCode();
        }

        public final String toString() {
            return this.f16263c + this.f16264d.mo13190b();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List<b> f16259a = new ArrayList();

        /* JADX INFO: renamed from: a */
        private a m12682a(String str, String... strArr) {
            if (str == null) {
                throw new NullPointerException("pattern == null");
            }
            for (String str2 : strArr) {
                this.f16259a.add(new b(str, str2));
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C5015g m12683a() {
            return new C5015g(new LinkedHashSet(this.f16259a), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12681a(String str, List<Certificate> list) {
        List listEmptyList = Collections.emptyList();
        for (b bVar : this.f16257b) {
            if (bVar.f16261a.startsWith("*.")) {
                int iIndexOf = str.indexOf(46);
                if ((str.length() - iIndexOf) - 1 == bVar.f16262b.length()) {
                    String str2 = bVar.f16262b;
                    if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                        if (listEmptyList.isEmpty()) {
                            listEmptyList = new ArrayList();
                        }
                        listEmptyList.add(bVar);
                    }
                }
            } else if (str.equals(bVar.f16262b)) {
                if (listEmptyList.isEmpty()) {
                }
                listEmptyList.add(bVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        AbstractC4991c abstractC4991c = this.f16258c;
        if (abstractC4991c != null) {
            list = abstractC4991c.mo12409a(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listEmptyList.size();
            C5040f c5040fM12679b = null;
            C5040f c5040fMo13193d = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar2 = (b) listEmptyList.get(i2);
                if (bVar2.f16263c.equals("sha256/")) {
                    if (c5040fM12679b == null) {
                        c5040fM12679b = m12679b(x509Certificate);
                    }
                    if (bVar2.f16264d.equals(c5040fM12679b)) {
                        return;
                    }
                } else if (bVar2.f16263c.equals("sha1/")) {
                    if (c5040fMo13193d == null) {
                        c5040fMo13193d = C5040f.m13158a(x509Certificate.getPublicKey().getEncoded()).mo13193d();
                    }
                    if (bVar2.f16264d.equals(c5040fMo13193d)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + bVar2.f16263c);
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(m12676a((Certificate) x509Certificate2));
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        int size4 = listEmptyList.size();
        for (int i4 = 0; i4 < size4; i4++) {
            b bVar3 = (b) listEmptyList.get(i4);
            sb.append("\n    ");
            sb.append(bVar3);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }
}
