package p007cj.mobile.p013jt.core.p014ui.gif;

import android.util.Log;
import com.meishu.sdk.core.view.gif.GifHeaderParser;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.gif.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2560d {

    /* JADX INFO: renamed from: b */
    public ByteBuffer f3986b;

    /* JADX INFO: renamed from: c */
    public C2559c f3987c;

    /* JADX INFO: renamed from: a */
    public final byte[] f3985a = new byte[256];

    /* JADX INFO: renamed from: d */
    public int f3988d = 0;

    /* JADX INFO: renamed from: a */
    public final int[] m1757a(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f3986b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable(GifHeaderParser.TAG, 3)) {
                Log.d(GifHeaderParser.TAG, "Format Error Reading Color Table", e);
            }
            this.f3987c.f3974b = 1;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public final int m1758b() {
        try {
            return this.f3986b.get() & 255;
        } catch (Exception unused) {
            this.f3987c.f3974b = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1759c() {
        int iM1758b = m1758b();
        this.f3988d = iM1758b;
        if (iM1758b <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f3988d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f3986b.get(this.f3985a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable(GifHeaderParser.TAG, 3)) {
                    Log.d(GifHeaderParser.TAG, "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f3988d, e);
                }
                this.f3987c.f3974b = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1760d() {
        int iM1758b;
        do {
            try {
                iM1758b = m1758b();
                ByteBuffer byteBuffer = this.f3986b;
                byteBuffer.position(byteBuffer.position() + iM1758b);
            } catch (IllegalArgumentException unused) {
                return;
            }
        } while (iM1758b > 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1756a() {
        return this.f3987c.f3974b != 0;
    }
}
