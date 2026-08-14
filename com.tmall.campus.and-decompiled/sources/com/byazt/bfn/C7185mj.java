package com.byazt.bfn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.bfn.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 120})
public class C7185mj extends AbstractC7188w {
    public C7185mj(C7182g c7182g) {
        super(c7182g);
    }

    /* JADX INFO: renamed from: vf */
    public int[] m29451vf(int i) throws IOException {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = readInt();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    public void m29447vf() throws IOException {
        skipBytes(4);
    }

    /* JADX INFO: renamed from: vf */
    public void m29449vf(int i, int i2) throws IOException {
        int i3 = readInt();
        if (i3 != i && i3 != i2) {
            throw new IOException(String.format("Expected: 0x%08x or 0x%08x, got: 0x%08x", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29450vf(short s) throws IOException {
        short s2 = readShort();
        if (s2 != s) {
            throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", Short.valueOf(s), Short.valueOf(s2)));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29448vf(byte b) throws IOException {
        byte b2 = readByte();
        if (b2 != b) {
            throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", Byte.valueOf(b), Byte.valueOf(b2)));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29446a(int i, int i2) throws IOException {
        int i3 = readInt();
        if (i3 == i2 || i3 < i) {
            m29446a(i, -1);
        } else if (i3 != i) {
            throw new IOException(String.format("Expected: 0x%08x, got: 0x%08x", Integer.valueOf(i), Integer.valueOf(i3)));
        }
    }

    @Override // com.byazt.bfn.AbstractC7188w, java.io.DataInput
    public final int skipBytes(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int iSkipBytes = super.skipBytes(i - i2);
            if (iSkipBytes <= 0) {
                break;
            }
            i2 += iSkipBytes;
        }
        return i2;
    }
}
