package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p168a.C4940c;
import com.anythink.core.common.p164n.p166b.p167a.p168a.C4941d;
import com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4939b;
import com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4961f;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4966k;
import com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.AbstractC5042h;
import com.anythink.core.common.p164n.p179c.AbstractC5043i;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import mtopsdk.network.impl.ResponseProtocolType;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5011c implements Closeable, Flushable {

    /* JADX INFO: renamed from: e */
    private static final int f16191e = 201105;

    /* JADX INFO: renamed from: f */
    private static final int f16192f = 0;

    /* JADX INFO: renamed from: g */
    private static final int f16193g = 1;

    /* JADX INFO: renamed from: h */
    private static final int f16194h = 2;

    /* JADX INFO: renamed from: a */
    final InterfaceC4943f f16195a;

    /* JADX INFO: renamed from: b */
    final C4941d f16196b;

    /* JADX INFO: renamed from: c */
    int f16197c;

    /* JADX INFO: renamed from: d */
    int f16198d;

    /* JADX INFO: renamed from: i */
    private int f16199i;

    /* JADX INFO: renamed from: j */
    private int f16200j;

    /* JADX INFO: renamed from: k */
    private int f16201k;

    private C5011c(File file, long j) {
        this(file, j, InterfaceC4983a.f15976a);
    }

    private C5011c(File file, long j, InterfaceC4983a interfaceC4983a) {
        this.f16195a = new InterfaceC4943f() { // from class: com.anythink.core.common.n.b.c.1
            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: a */
            public final C5004af mo11957a(C5002ad c5002ad) {
                return C5011c.this.m12640a(c5002ad);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: a */
            public final InterfaceC4939b mo11956a(C5004af c5004af) {
                return C5011c.this.m12639a(c5004af);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: b */
            public final void mo11961b(C5002ad c5002ad) {
                C5011c.this.m12643b(c5002ad);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: a */
            public final void mo11960a(C5004af c5004af, C5004af c5004af2) {
                C5011c.m12625a(c5004af, c5004af2);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: a */
            public final void mo11958a() {
                C5011c.this.m12641a();
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f
            /* JADX INFO: renamed from: a */
            public final void mo11959a(C4940c c4940c) {
                C5011c.this.m12642a(c4940c);
            }
        };
        this.f16196b = C4941d.m11913a(interfaceC4983a, file, j);
    }

    /* JADX INFO: renamed from: a */
    private static String m12623a(C5030v c5030v) {
        return C5040f.m13154a(c5030v.toString()).mo13191c().mo13196g();
    }

    /* JADX INFO: renamed from: b */
    public final void m12643b(C5002ad c5002ad) {
        this.f16196b.m11929c(m12623a(c5002ad.f16126a));
    }

    /* JADX INFO: renamed from: a */
    public static void m12625a(C5004af c5004af, C5004af c5004af2) {
        C4941d.a aVarM11953a;
        c cVar = new c(c5004af2);
        try {
            aVarM11953a = ((b) c5004af.f16151g).f16215a.m11953a();
            if (aVarM11953a != null) {
                try {
                    cVar.m12649a(aVarM11953a);
                    aVarM11953a.m11944b();
                } catch (IOException unused) {
                    m12624a(aVarM11953a);
                }
            }
        } catch (IOException unused2) {
            aVarM11953a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m12624a(C4941d.a aVar) {
        if (aVar != null) {
            try {
                aVar.m11945c();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12626b() {
        this.f16196b.m11923a();
    }

    /* JADX INFO: renamed from: c */
    private void m12627c() {
        this.f16196b.m11935i();
    }

    /* JADX INFO: renamed from: d */
    private void m12628d() {
        this.f16196b.m11936j();
    }

    /* JADX INFO: renamed from: e */
    private Iterator<String> m12629e() {
        return new Iterator<String>() { // from class: com.anythink.core.common.n.b.c.2

            /* JADX INFO: renamed from: a */
            final Iterator<C4941d.c> f16203a;

            /* JADX INFO: renamed from: b */
            String f16204b;

            /* JADX INFO: renamed from: c */
            boolean f16205c;

            {
                this.f16203a = C5011c.this.f16196b.m11937k();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.f16204b != null) {
                    return true;
                }
                this.f16205c = false;
                while (this.f16203a.hasNext()) {
                    try {
                        C4941d.c next = this.f16203a.next();
                        try {
                            continue;
                            this.f16204b = C5048n.m13228a(next.m11954a(0)).mo13143w();
                            next.close();
                            return true;
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                }
                return false;
            }

            /* JADX INFO: renamed from: a */
            private String m12644a() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = this.f16204b;
                this.f16204b = null;
                this.f16205c = true;
                return str;
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (!this.f16205c) {
                    throw new IllegalStateException("remove() before next()");
                }
                this.f16203a.remove();
            }

            @Override // java.util.Iterator
            public final /* synthetic */ String next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                String str = this.f16204b;
                this.f16204b = null;
                this.f16205c = true;
                return str;
            }
        };
    }

    /* JADX INFO: renamed from: f */
    private synchronized int m12630f() {
        return this.f16198d;
    }

    /* JADX INFO: renamed from: g */
    private synchronized int m12631g() {
        return this.f16197c;
    }

    /* JADX INFO: renamed from: h */
    private long m12632h() {
        return this.f16196b.m11931e();
    }

    /* JADX INFO: renamed from: i */
    private long m12633i() {
        return this.f16196b.m11930d();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.f16196b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f16196b.close();
    }

    /* JADX INFO: renamed from: j */
    private File m12634j() {
        return this.f16196b.m11928c();
    }

    /* JADX INFO: renamed from: k */
    private boolean m12635k() {
        return this.f16196b.m11933g();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12642a(C4940c c4940c) {
        this.f16201k++;
        if (c4940c.f15499a != null) {
            this.f16199i++;
        } else {
            if (c4940c.f15500b != null) {
                this.f16200j++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12641a() {
        this.f16200j++;
    }

    /* JADX INFO: renamed from: l */
    private synchronized int m12636l() {
        return this.f16199i;
    }

    /* JADX INFO: renamed from: m */
    private synchronized int m12637m() {
        return this.f16200j;
    }

    /* JADX INFO: renamed from: n */
    private synchronized int m12638n() {
        return this.f16201k;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.c$a */
    public final class a implements InterfaceC4939b {

        /* JADX INFO: renamed from: a */
        boolean f16207a;

        /* JADX INFO: renamed from: c */
        private final C4941d.a f16209c;

        /* JADX INFO: renamed from: d */
        private InterfaceC5056v f16210d;

        /* JADX INFO: renamed from: e */
        private InterfaceC5056v f16211e;

        public a(final C4941d.a aVar) {
            this.f16209c = aVar;
            InterfaceC5056v interfaceC5056vM11942a = aVar.m11942a(1);
            this.f16210d = interfaceC5056vM11942a;
            this.f16211e = new AbstractC5042h(interfaceC5056vM11942a) { // from class: com.anythink.core.common.n.b.c.a.1
                @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    synchronized (C5011c.this) {
                        try {
                            a aVar2 = a.this;
                            if (aVar2.f16207a) {
                                return;
                            }
                            aVar2.f16207a = true;
                            C5011c.this.f16197c++;
                            super.close();
                            aVar.m11944b();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4939b
        /* JADX INFO: renamed from: a */
        public final void mo11904a() {
            synchronized (C5011c.this) {
                try {
                    if (this.f16207a) {
                        return;
                    }
                    this.f16207a = true;
                    C5011c.this.f16198d++;
                    C4955c.m12084a(this.f16210d);
                    try {
                        this.f16209c.m11945c();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4939b
        /* JADX INFO: renamed from: b */
        public final InterfaceC5056v mo11905b() {
            return this.f16211e;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private static final String f16221a;

        /* JADX INFO: renamed from: b */
        private static final String f16222b;

        /* JADX INFO: renamed from: c */
        private final String f16223c;

        /* JADX INFO: renamed from: d */
        private final C5029u f16224d;

        /* JADX INFO: renamed from: e */
        private final String f16225e;

        /* JADX INFO: renamed from: f */
        private final EnumC5000ab f16226f;

        /* JADX INFO: renamed from: g */
        private final int f16227g;

        /* JADX INFO: renamed from: h */
        private final String f16228h;

        /* JADX INFO: renamed from: i */
        private final C5029u f16229i;

        /* JADX INFO: renamed from: j */
        private final C5028t f16230j;

        /* JADX INFO: renamed from: k */
        private final long f16231k;

        /* JADX INFO: renamed from: l */
        private final long f16232l;

        static {
            StringBuilder sb = new StringBuilder();
            C4986c.m12420e();
            sb.append(C4986c.m12421f());
            sb.append("-Sent-Millis");
            f16221a = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            C4986c.m12420e();
            sb2.append(C4986c.m12421f());
            sb2.append("-Received-Millis");
            f16222b = sb2.toString();
        }

        public c(InterfaceC5057w interfaceC5057w) {
            EnumC5007ai enumC5007aiM12610a;
            try {
                InterfaceC5039e interfaceC5039eM13228a = C5048n.m13228a(interfaceC5057w);
                this.f16223c = interfaceC5039eM13228a.mo13143w();
                this.f16225e = interfaceC5039eM13228a.mo13143w();
                C5029u.a aVar = new C5029u.a();
                int iM12622a = C5011c.m12622a(interfaceC5039eM13228a);
                for (int i = 0; i < iM12622a; i++) {
                    aVar.m12830a(interfaceC5039eM13228a.mo13143w());
                }
                this.f16224d = aVar.m12832a();
                C4966k c4966kM12170a = C4966k.m12170a(interfaceC5039eM13228a.mo13143w());
                this.f16226f = c4966kM12170a.f15706d;
                this.f16227g = c4966kM12170a.f15707e;
                this.f16228h = c4966kM12170a.f15708f;
                C5029u.a aVar2 = new C5029u.a();
                int iM12622a2 = C5011c.m12622a(interfaceC5039eM13228a);
                for (int i2 = 0; i2 < iM12622a2; i2++) {
                    aVar2.m12830a(interfaceC5039eM13228a.mo13143w());
                }
                String str = f16221a;
                String strM12836c = aVar2.m12836c(str);
                String str2 = f16222b;
                String strM12836c2 = aVar2.m12836c(str2);
                aVar2.m12833b(str);
                aVar2.m12833b(str2);
                this.f16231k = strM12836c != null ? Long.parseLong(strM12836c) : 0L;
                this.f16232l = strM12836c2 != null ? Long.parseLong(strM12836c2) : 0L;
                this.f16229i = aVar2.m12832a();
                if (m12647a()) {
                    String strMo13143w = interfaceC5039eM13228a.mo13143w();
                    if (strMo13143w.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo13143w + "\"");
                    }
                    C5017i c5017iM12690a = C5017i.m12690a(interfaceC5039eM13228a.mo13143w());
                    List<Certificate> listM12645a = m12645a(interfaceC5039eM13228a);
                    List<Certificate> listM12645a2 = m12645a(interfaceC5039eM13228a);
                    if (!interfaceC5039eM13228a.mo13111g()) {
                        enumC5007aiM12610a = EnumC5007ai.m12610a(interfaceC5039eM13228a.mo13143w());
                    } else {
                        enumC5007aiM12610a = EnumC5007ai.SSL_3_0;
                    }
                    this.f16230j = C5028t.m12799a(enumC5007aiM12610a, c5017iM12690a, listM12645a, listM12645a2);
                } else {
                    this.f16230j = null;
                }
                interfaceC5057w.close();
            } catch (Throwable th) {
                interfaceC5057w.close();
                throw th;
            }
        }

        public c(C5004af c5004af) {
            this.f16223c = c5004af.f16145a.f16126a.toString();
            this.f16224d = C4960e.m12134c(c5004af);
            this.f16225e = c5004af.f16145a.f16127b;
            this.f16226f = c5004af.f16146b;
            this.f16227g = c5004af.f16147c;
            this.f16228h = c5004af.f16148d;
            this.f16229i = c5004af.f16150f;
            this.f16230j = c5004af.f16149e;
            this.f16231k = c5004af.f16155k;
            this.f16232l = c5004af.f16156l;
        }

        /* JADX INFO: renamed from: a */
        public final void m12649a(C4941d.a aVar) throws IOException {
            InterfaceC5038d interfaceC5038dM13227a = C5048n.m13227a(aVar.m11942a(0));
            interfaceC5038dM13227a.mo13085b(this.f16223c).mo13125l(10);
            interfaceC5038dM13227a.mo13085b(this.f16225e).mo13125l(10);
            interfaceC5038dM13227a.mo13132o(this.f16224d.m12818a()).mo13125l(10);
            int iM12818a = this.f16224d.m12818a();
            for (int i = 0; i < iM12818a; i++) {
                interfaceC5038dM13227a.mo13085b(this.f16224d.m12819a(i)).mo13085b(ResponseProtocolType.COMMENT).mo13085b(this.f16224d.m12822b(i)).mo13125l(10);
            }
            interfaceC5038dM13227a.mo13085b(new C4966k(this.f16226f, this.f16227g, this.f16228h).toString()).mo13125l(10);
            interfaceC5038dM13227a.mo13132o(this.f16229i.m12818a() + 2).mo13125l(10);
            int iM12818a2 = this.f16229i.m12818a();
            for (int i2 = 0; i2 < iM12818a2; i2++) {
                interfaceC5038dM13227a.mo13085b(this.f16229i.m12819a(i2)).mo13085b(ResponseProtocolType.COMMENT).mo13085b(this.f16229i.m12822b(i2)).mo13125l(10);
            }
            interfaceC5038dM13227a.mo13085b(f16221a).mo13085b(ResponseProtocolType.COMMENT).mo13132o(this.f16231k).mo13125l(10);
            interfaceC5038dM13227a.mo13085b(f16222b).mo13085b(ResponseProtocolType.COMMENT).mo13132o(this.f16232l).mo13125l(10);
            if (m12647a()) {
                interfaceC5038dM13227a.mo13125l(10);
                interfaceC5038dM13227a.mo13085b(this.f16230j.m12805b().f16388bq).mo13125l(10);
                m12646a(interfaceC5038dM13227a, this.f16230j.m12806c());
                m12646a(interfaceC5038dM13227a, this.f16230j.m12807d());
                interfaceC5038dM13227a.mo13085b(this.f16230j.m12804a().f16189f).mo13125l(10);
            }
            interfaceC5038dM13227a.close();
        }

        /* JADX INFO: renamed from: a */
        private boolean m12647a() {
            return this.f16223c.startsWith("https://");
        }

        /* JADX INFO: renamed from: a */
        private static List<Certificate> m12645a(InterfaceC5039e interfaceC5039e) throws IOException {
            int iM12622a = C5011c.m12622a(interfaceC5039e);
            if (iM12622a == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM12622a);
                for (int i = 0; i < iM12622a; i++) {
                    String strMo13143w = interfaceC5039e.mo13143w();
                    C5037c c5037c = new C5037c();
                    c5037c.mo13100d(C5040f.m13163b(strMo13143w));
                    arrayList.add(certificateFactory.generateCertificate(c5037c.mo13116i()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        private static void m12646a(InterfaceC5038d interfaceC5038d, List<Certificate> list) throws IOException {
            try {
                interfaceC5038d.mo13132o(list.size()).mo13125l(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    interfaceC5038d.mo13085b(C5040f.m13158a(list.get(i).getEncoded()).mo13190b()).mo13125l(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12650a(C5002ad c5002ad, C5004af c5004af) {
            return this.f16223c.equals(c5002ad.f16126a.toString()) && this.f16225e.equals(c5002ad.f16127b) && C4960e.m12128a(c5004af, this.f16224d, c5002ad);
        }

        /* JADX INFO: renamed from: a */
        public final C5004af m12648a(C4941d.c cVar) {
            String strM12820a = this.f16229i.m12820a("Content-Type");
            String strM12820a2 = this.f16229i.m12820a(Constants.Protocol.CONTENT_LENGTH);
            C5002ad c5002adM12545b = new C5002ad.a().m12541a(this.f16223c).m12542a(this.f16225e, (AbstractC5003ae) null).m12539a(this.f16224d).m12545b();
            C5004af.a aVar = new C5004af.a();
            aVar.f16159a = c5002adM12545b;
            aVar.f16160b = this.f16226f;
            aVar.f16161c = this.f16227g;
            aVar.f16162d = this.f16228h;
            C5004af.a aVarM12589a = aVar.m12589a(this.f16229i);
            aVarM12589a.f16165g = new b(cVar, strM12820a, strM12820a2);
            aVarM12589a.f16163e = this.f16230j;
            aVarM12589a.f16169k = this.f16231k;
            aVarM12589a.f16170l = this.f16232l;
            return aVarM12589a.m12592a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m12622a(InterfaceC5039e interfaceC5039e) throws IOException {
        try {
            long jMo13138r = interfaceC5039e.mo13138r();
            String strMo13143w = interfaceC5039e.mo13143w();
            if (jMo13138r >= 0 && jMo13138r <= 2147483647L && strMo13143w.isEmpty()) {
                return (int) jMo13138r;
            }
            throw new IOException("expected an int but was \"" + jMo13138r + strMo13143w + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.c$b */
    public static class b extends AbstractC5005ag {

        /* JADX INFO: renamed from: a */
        final C4941d.c f16215a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5039e f16216b;

        /* JADX INFO: renamed from: c */
        private final String f16217c;

        /* JADX INFO: renamed from: d */
        private final String f16218d;

        public b(final C4941d.c cVar, String str, String str2) {
            this.f16215a = cVar;
            this.f16217c = str;
            this.f16218d = str2;
            this.f16216b = C5048n.m13228a(new AbstractC5043i(cVar.m11954a(1)) { // from class: com.anythink.core.common.n.b.c.b.1
                @Override // com.anythink.core.common.p164n.p179c.AbstractC5043i, com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
        /* JADX INFO: renamed from: a */
        public final C5032x mo12158a() {
            String str = this.f16217c;
            if (str != null) {
                return C5032x.m12926b(str);
            }
            return null;
        }

        @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
        /* JADX INFO: renamed from: b */
        public final long mo12159b() {
            try {
                String str = this.f16218d;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
        /* JADX INFO: renamed from: c */
        public final InterfaceC5039e mo12160c() {
            return this.f16216b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5004af m12640a(C5002ad c5002ad) {
        try {
            C4941d.c cVarM11922a = this.f16196b.m11922a(m12623a(c5002ad.f16126a));
            if (cVarM11922a == null) {
                return null;
            }
            try {
                c cVar = new c(cVarM11922a.m11954a(0));
                C5004af c5004afM12648a = cVar.m12648a(cVarM11922a);
                if (cVar.m12650a(c5002ad, c5004afM12648a)) {
                    return c5004afM12648a;
                }
                C4955c.m12084a(c5004afM12648a.f16151g);
                return null;
            } catch (IOException unused) {
                C4955c.m12084a(cVarM11922a);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4939b m12639a(C5004af c5004af) {
        C4941d.a aVarM11926b;
        String str = c5004af.f16145a.f16127b;
        if (C4961f.m12140a(str)) {
            try {
                m12643b(c5004af.f16145a);
            } catch (IOException unused) {
            }
            return null;
        }
        if (!str.equals("GET") || C4960e.m12132b(c5004af)) {
            return null;
        }
        c cVar = new c(c5004af);
        try {
            aVarM11926b = this.f16196b.m11926b(m12623a(c5004af.f16145a.f16126a));
            if (aVarM11926b == null) {
                return null;
            }
            try {
                cVar.m12649a(aVarM11926b);
                return new a(aVarM11926b);
            } catch (IOException unused2) {
                m12624a(aVarM11926b);
                return null;
            }
        } catch (IOException unused3) {
            aVarM11926b = null;
        }
    }
}
