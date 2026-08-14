package com.byazt.p577p;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.p.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, 71})
public class C9429dt {

    /* JADX INFO: renamed from: a */
    public boolean f42076a;

    /* JADX INFO: renamed from: t */
    public int f42077t;

    /* JADX INFO: renamed from: vf */
    public InputStream f42078vf;

    public C9429dt() {
    }

    public C9429dt(InputStream inputStream, boolean z) {
        m45047vf(inputStream, z);
    }

    /* JADX INFO: renamed from: vf */
    public final void m45047vf(InputStream inputStream, boolean z) {
        this.f42078vf = inputStream;
        this.f42076a = z;
        this.f42077t = 0;
    }

    /* JADX INFO: renamed from: vf */
    public final void m45046vf() {
        InputStream inputStream = this.f42078vf;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            m45047vf(null, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m45041a() throws IOException {
        return m45045vf(4);
    }

    /* JADX INFO: renamed from: vf */
    public final int m45045vf(int i) throws IOException {
        if (i >= 0 && i <= 4) {
            int i2 = 0;
            if (this.f42076a) {
                for (int i3 = (i - 1) * 8; i3 >= 0; i3 -= 8) {
                    int i4 = this.f42078vf.read();
                    if (i4 == -1) {
                        throw new EOFException();
                    }
                    this.f42077t++;
                    i2 |= i4 << i3;
                }
                return i2;
            }
            int i5 = i * 8;
            int i6 = 0;
            while (i2 != i5) {
                int i7 = this.f42078vf.read();
                if (i7 == -1) {
                    throw new EOFException();
                }
                this.f42077t++;
                i6 |= i7 << i2;
                i2 += 8;
            }
            return i6;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: a */
    public final int[] m45042a(int i) throws IOException {
        int[] iArr = new int[i];
        m45048vf(iArr, 0, i);
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    public final void m45048vf(int[] iArr, int i, int i2) throws IOException {
        while (i2 > 0) {
            iArr[i] = m45041a();
            i2--;
            i++;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m45044t(int i) throws IOException {
        if (i > 0) {
            long j = i;
            long jSkip = this.f42078vf.skip(j);
            this.f42077t = (int) (((long) this.f42077t) + jSkip);
            if (jSkip != j) {
                throw new EOFException();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m45043t() throws IOException {
        m45044t(4);
    }
}
