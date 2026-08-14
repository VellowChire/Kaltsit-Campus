package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.p1168a.C15479a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15478a implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int bjq;
    private boolean bjr;
    private long bjs;
    private byte[] buf;
    private boolean eof;
    private int offset;
    private InputStream stream;

    public C15478a(InputStream inputStream) {
        this(inputStream, 16384);
    }

    private C15478a(InputStream inputStream, int i) {
        this.eof = false;
        this.bjr = true;
        this.bjs = 0L;
        this.stream = inputStream;
        this.buf = new byte[16384];
    }

    /* JADX INFO: renamed from: a */
    public final int m70482a(InterfaceC15507f interfaceC15507f) {
        return m70481a(interfaceC15507f, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    private int m70481a(InterfaceC15507f interfaceC15507f, int i) {
        m70480SC();
        if (i <= 0 || i >= this.bjq) {
            i = this.bjq;
        }
        if (i > 0) {
            int iMo70468a = interfaceC15507f.mo70468a(this.buf, this.offset, i);
            if (iMo70468a > 0) {
                this.offset += iMo70468a;
                this.bjq -= iMo70468a;
            }
            if (iMo70468a > 0) {
                return iMo70468a;
            }
            if (!interfaceC15507f.isDone()) {
                new PngjException("This should not happen!");
            }
            return -1;
        }
        if (!this.eof) {
            new PngjException("This should not happen");
        }
        return interfaceC15507f.isDone() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m70483b(InterfaceC15507f interfaceC15507f, int i) {
        int i2 = 36;
        while (i2 > 0) {
            int iM70481a = m70481a(interfaceC15507f, i2);
            if (iM70481a <= 0) {
                return iM70481a;
            }
            i2 -= iM70481a;
        }
        return 36;
    }

    /* JADX INFO: renamed from: SC */
    private void m70480SC() {
        if (this.bjq > 0 || this.eof) {
            return;
        }
        try {
            this.offset = 0;
            int i = this.stream.read(this.buf);
            this.bjq = i;
            if (i == 0) {
                new PngjException("This should not happen: stream.read(buf) returned 0");
            } else if (i < 0) {
                close();
            } else {
                this.bjs += (long) i;
            }
        } catch (IOException e) {
            new PngjException(e);
        }
    }

    /* JADX INFO: renamed from: ch */
    public final void m70484ch(boolean z) {
        this.bjr = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.eof = true;
        this.buf = null;
        this.bjq = 0;
        this.offset = 0;
        InputStream inputStream = this.stream;
        if (inputStream != null && this.bjr) {
            C15479a.closeQuietly(inputStream);
        }
        this.stream = null;
    }
}
