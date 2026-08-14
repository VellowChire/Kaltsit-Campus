package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ae */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5003ae {
    /* JADX INFO: renamed from: c */
    private static boolean m12551c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m12552d() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public abstract C5032x mo12553a();

    /* JADX INFO: renamed from: a */
    public abstract void mo12554a(InterfaceC5038d interfaceC5038d);

    /* JADX INFO: renamed from: b */
    public long mo12555b() {
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5003ae m12548a(C5032x c5032x, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (c5032x != null) {
            Charset charsetM12930a = c5032x.m12930a((Charset) null);
            if (charsetM12930a == null) {
                c5032x = C5032x.m12926b(c5032x + "; charset=utf-8");
            } else {
                charset = charsetM12930a;
            }
        }
        byte[] bytes = str.getBytes(charset);
        return m12550a(c5032x, bytes, bytes.length);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5003ae m12546a(final C5032x c5032x, final C5040f c5040f) {
        return new AbstractC5003ae() { // from class: com.anythink.core.common.n.b.ae.1
            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final C5032x mo12553a() {
                return c5032x;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: b */
            public final long mo12555b() {
                return c5040f.mo13199j();
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final void mo12554a(InterfaceC5038d interfaceC5038d) {
                interfaceC5038d.mo13100d(c5040f);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5003ae m12549a(C5032x c5032x, byte[] bArr) {
        return m12550a(c5032x, bArr, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5003ae m12550a(final C5032x c5032x, final byte[] bArr, final int i) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        C4955c.m12083a(bArr.length, i);
        return new AbstractC5003ae() { // from class: com.anythink.core.common.n.b.ae.2

            /* JADX INFO: renamed from: d */
            final /* synthetic */ int f16142d = 0;

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final C5032x mo12553a() {
                return c5032x;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: b */
            public final long mo12555b() {
                return i;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final void mo12554a(InterfaceC5038d interfaceC5038d) {
                interfaceC5038d.mo13097c(bArr, this.f16142d, i);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5003ae m12547a(final C5032x c5032x, final File file) {
        if (file == null) {
            throw new NullPointerException("file == null");
        }
        return new AbstractC5003ae() { // from class: com.anythink.core.common.n.b.ae.3
            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final C5032x mo12553a() {
                return c5032x;
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: b */
            public final long mo12555b() {
                return file.length();
            }

            @Override // com.anythink.core.common.p164n.p166b.AbstractC5003ae
            /* JADX INFO: renamed from: a */
            public final void mo12554a(InterfaceC5038d interfaceC5038d) {
                InterfaceC5057w interfaceC5057wM13233a = C5048n.m13233a(file);
                try {
                    interfaceC5038d.mo13065a(interfaceC5057wM13233a);
                    if (interfaceC5057wM13233a != null) {
                        interfaceC5057wM13233a.close();
                    }
                } catch (Throwable th) {
                    if (interfaceC5057wM13233a != null) {
                        try {
                            interfaceC5057wM13233a.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        };
    }
}
