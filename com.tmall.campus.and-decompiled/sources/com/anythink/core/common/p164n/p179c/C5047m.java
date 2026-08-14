package com.anythink.core.common.p164n.p179c;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5047m implements InterfaceC5057w {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5039e f16620a;

    /* JADX INFO: renamed from: b */
    private final Inflater f16621b;

    /* JADX INFO: renamed from: c */
    private int f16622c;

    /* JADX INFO: renamed from: d */
    private boolean f16623d;

    private C5047m(InterfaceC5057w interfaceC5057w, Inflater inflater) {
        this(C5048n.m13228a(interfaceC5057w), inflater);
    }

    public C5047m(InterfaceC5039e interfaceC5039e, Inflater inflater) {
        if (interfaceC5039e == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f16620a = interfaceC5039e;
        this.f16621b = inflater;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a_ */
    public final long mo11903a_(C5037c c5037c, long j) throws IOException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.f16623d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            z = false;
            if (this.f16621b.needsInput()) {
                m13226c();
                if (this.f16621b.getRemaining() != 0) {
                    throw new IllegalStateException("?");
                }
                if (this.f16620a.mo13111g()) {
                    z = true;
                } else {
                    C5053s c5053s = this.f16620a.mo13094c().f16579b;
                    int i = c5053s.f16650e;
                    int i2 = c5053s.f16649d;
                    int i3 = i - i2;
                    this.f16622c = i3;
                    this.f16621b.setInput(c5053s.f16648c, i2, i3);
                }
            }
            try {
                C5053s c5053sM13109g = c5037c.m13109g(1);
                int iInflate = this.f16621b.inflate(c5053sM13109g.f16648c, c5053sM13109g.f16650e, (int) Math.min(j, 8192 - c5053sM13109g.f16650e));
                if (iInflate > 0) {
                    c5053sM13109g.f16650e += iInflate;
                    long j2 = iInflate;
                    c5037c.f16580c += j2;
                    return j2;
                }
                if (!this.f16621b.finished() && !this.f16621b.needsDictionary()) {
                }
                m13226c();
                if (c5053sM13109g.f16649d != c5053sM13109g.f16650e) {
                    return -1L;
                }
                c5037c.f16579b = c5053sM13109g.m13252c();
                C5054t.m13255a(c5053sM13109g);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX INFO: renamed from: b */
    private boolean m13225b() {
        if (!this.f16621b.needsInput()) {
            return false;
        }
        m13226c();
        if (this.f16621b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.f16620a.mo13111g()) {
            return true;
        }
        C5053s c5053s = this.f16620a.mo13094c().f16579b;
        int i = c5053s.f16650e;
        int i2 = c5053s.f16649d;
        int i3 = i - i2;
        this.f16622c = i3;
        this.f16621b.setInput(c5053s.f16648c, i2, i3);
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m13226c() {
        int i = this.f16622c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.f16621b.getRemaining();
        this.f16622c -= remaining;
        this.f16620a.mo13117i(remaining);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a */
    public final C5058x mo11902a() {
        return this.f16620a.mo11902a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f16623d) {
            return;
        }
        this.f16621b.end();
        this.f16623d = true;
        this.f16620a.close();
    }
}
