package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ag */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5005ag implements Closeable {

    /* JADX INFO: renamed from: a */
    private Reader f16172a;

    /* JADX INFO: renamed from: a */
    public abstract C5032x mo12158a();

    /* JADX INFO: renamed from: b */
    public abstract long mo12159b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC5039e mo12160c();

    /* JADX INFO: renamed from: e */
    private InputStream m12601e() {
        return mo12160c().mo13116i();
    }

    /* JADX INFO: renamed from: f */
    private byte[] m12602f() throws IOException {
        long jMo12159b = mo12159b();
        if (jMo12159b > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: ".concat(String.valueOf(jMo12159b)));
        }
        InterfaceC5039e interfaceC5039eMo12160c = mo12160c();
        try {
            byte[] bArrMo13145y = interfaceC5039eMo12160c.mo13145y();
            interfaceC5039eMo12160c.close();
            if (jMo12159b == -1 || jMo12159b == bArrMo13145y.length) {
                return bArrMo13145y;
            }
            throw new IOException("Content-Length (" + jMo12159b + ") and stream length (" + bArrMo13145y.length + ") disagree");
        } catch (Throwable th) {
            if (interfaceC5039eMo12160c != null) {
                try {
                    interfaceC5039eMo12160c.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private Reader m12603g() {
        Reader reader = this.f16172a;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(mo12160c(), m12604h());
        this.f16172a = aVar;
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public final String m12605d() {
        InterfaceC5039e interfaceC5039eMo12160c = mo12160c();
        try {
            String strMo13076a = interfaceC5039eMo12160c.mo13076a(C4955c.m12076a(interfaceC5039eMo12160c, m12604h()));
            interfaceC5039eMo12160c.close();
            return strMo13076a;
        } catch (Throwable th) {
            if (interfaceC5039eMo12160c != null) {
                try {
                    interfaceC5039eMo12160c.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private Charset m12604h() {
        C5032x c5032xMo12158a = mo12158a();
        return c5032xMo12158a != null ? c5032xMo12158a.m12930a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C4955c.m12084a(mo12160c());
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5005ag m12599a(C5032x c5032x, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (c5032x != null) {
            Charset charsetM12930a = c5032x.m12930a((Charset) null);
            if (charsetM12930a == null) {
                c5032x = C5032x.m12926b(c5032x + "; charset=utf-8");
            } else {
                charset = charsetM12930a;
            }
        }
        C5037c c5037cMo13088b = new C5037c().mo13088b(str, charset);
        return m12597a(c5032x, c5037cMo13088b.m13080b(), c5037cMo13088b);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5005ag m12600a(C5032x c5032x, byte[] bArr) {
        return m12597a(c5032x, bArr.length, new C5037c().mo13101d(bArr));
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5005ag m12598a(C5032x c5032x, C5040f c5040f) {
        return m12597a(c5032x, c5040f.mo13199j(), new C5037c().mo13100d(c5040f));
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5005ag m12597a(final C5032x c5032x, final long j, final InterfaceC5039e interfaceC5039e) {
        if (interfaceC5039e == null) {
            throw new NullPointerException("source == null");
        }
        return new AbstractC5005ag() { // from class: com.anythink.core.common.n.b.ag.1
            @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
            /* JADX INFO: renamed from: a */
            public final C5032x mo12158a() {
                return c5032x;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
            /* JADX INFO: renamed from: b */
            public final long mo12159b() {
                return j;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5005ag
            /* JADX INFO: renamed from: c */
            public final InterfaceC5039e mo12160c() {
                return interfaceC5039e;
            }
        };
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.ag$a */
    public static final class a extends Reader {

        /* JADX INFO: renamed from: a */
        private final InterfaceC5039e f16176a;

        /* JADX INFO: renamed from: b */
        private final Charset f16177b;

        /* JADX INFO: renamed from: c */
        private boolean f16178c;

        /* JADX INFO: renamed from: d */
        private Reader f16179d;

        public a(InterfaceC5039e interfaceC5039e, Charset charset) {
            this.f16176a = interfaceC5039e;
            this.f16177b = charset;
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i, int i2) throws IOException {
            if (this.f16178c) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.f16179d;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.f16176a.mo13116i(), C4955c.m12076a(this.f16176a, this.f16177b));
                this.f16179d = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.f16178c = true;
            Reader reader = this.f16179d;
            if (reader != null) {
                reader.close();
            } else {
                this.f16176a.close();
            }
        }
    }
}
