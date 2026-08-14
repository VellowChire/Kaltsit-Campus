package com.byazt.p574ov;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.ov.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 206, 63})
public class C9373a {

    /* JADX INFO: renamed from: a */
    public int f41553a;

    /* JADX INFO: renamed from: vf */
    public InputStream f41554vf;

    public C9373a(InputStream inputStream) {
        m44291vf(inputStream);
    }

    /* JADX INFO: renamed from: vf */
    public final void m44291vf(InputStream inputStream) {
        this.f41554vf = inputStream;
        this.f41553a = 0;
    }

    /* JADX INFO: renamed from: vf */
    public final void m44290vf() {
        InputStream inputStream = this.f41554vf;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            m44291vf((InputStream) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m44287a() throws IOException {
        int i = 0;
        for (int i2 = 0; i2 != 32; i2 += 8) {
            int i3 = this.f41554vf.read();
            if (i3 == -1) {
                throw new EOFException();
            }
            this.f41553a++;
            i |= i3 << i2;
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public final int[] m44292vf(int i) throws IOException {
        int[] iArr = new int[i];
        int i2 = 0;
        while (i > 0) {
            iArr[i2] = m44287a();
            i--;
            i2++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: t */
    public final void m44289t() throws IOException {
        long jSkip = this.f41554vf.skip(4L);
        this.f41553a = (int) (((long) this.f41553a) + jSkip);
        if (jSkip != 4) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44288a(int i) throws IOException {
        int iM44287a = m44287a();
        if (iM44287a != i) {
            throw new IOException(String.format("Expected: 0x%08x got: 0x%08x", Integer.valueOf(i), Integer.valueOf(iM44287a)));
        }
    }
}
