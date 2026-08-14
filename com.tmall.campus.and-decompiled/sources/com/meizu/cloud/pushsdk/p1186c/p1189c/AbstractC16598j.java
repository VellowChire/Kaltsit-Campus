package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1193g.C16614g;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.j */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16598j {
    /* JADX INFO: renamed from: a */
    public static AbstractC16598j m72662a(final C16595g c16595g, final File file) {
        if (file != null) {
            return new AbstractC16598j() { // from class: com.meizu.cloud.pushsdk.c.c.j.2
                @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
                /* JADX INFO: renamed from: a */
                public C16595g mo72555a() {
                    return c16595g;
                }

                @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
                /* JADX INFO: renamed from: a */
                public void mo72556a(InterfaceC16610c interfaceC16610c) throws IOException {
                    InterfaceC16620m interfaceC16620mM72753a = null;
                    try {
                        interfaceC16620mM72753a = C16614g.m72753a(file);
                        interfaceC16610c.mo72706a(interfaceC16620mM72753a);
                    } finally {
                        C16601m.m72689a(interfaceC16620mM72753a);
                    }
                }

                @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
                /* JADX INFO: renamed from: b */
                public long mo72557b() {
                    return file.length();
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC16598j m72663a(C16595g c16595g, String str) {
        Charset charset = C16601m.f61815c;
        if (c16595g != null) {
            Charset charsetM72630b = c16595g.m72630b();
            if (charsetM72630b == null) {
                c16595g = C16595g.m72628a(c16595g + "; charset=utf-8");
            } else {
                charset = charsetM72630b;
            }
        }
        return m72664a(c16595g, str.getBytes(charset));
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC16598j m72664a(C16595g c16595g, byte[] bArr) {
        return m72665a(c16595g, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC16598j m72665a(final C16595g c16595g, final byte[] bArr, final int i, final int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        C16601m.m72688a(bArr.length, i, i2);
        return new AbstractC16598j() { // from class: com.meizu.cloud.pushsdk.c.c.j.1
            @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
            /* JADX INFO: renamed from: a */
            public C16595g mo72555a() {
                return c16595g;
            }

            @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
            /* JADX INFO: renamed from: a */
            public void mo72556a(InterfaceC16610c interfaceC16610c) throws IOException {
                interfaceC16610c.mo72724c(bArr, i, i2);
            }

            @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16598j
            /* JADX INFO: renamed from: b */
            public long mo72557b() {
                return i2;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public abstract C16595g mo72555a();

    /* JADX INFO: renamed from: a */
    public abstract void mo72556a(InterfaceC16610c interfaceC16610c) throws IOException;

    /* JADX INFO: renamed from: b */
    public abstract long mo72557b() throws IOException;
}
