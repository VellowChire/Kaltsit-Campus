package p007cj.mobile;

import androidx.core.view.MotionEventCompat;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class _df {

    /* JADX INFO: renamed from: _a */
    public static final byte[] f712_a = {69, 120, 105, 102, 0, 0};

    /* JADX INFO: renamed from: _b */
    public static final int[] f713_b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: cj.mobile._df$_a */
    public static final class C1499_a {

        /* JADX INFO: renamed from: _a */
        public final ByteBuffer f714_a;

        public C1499_a(int i, byte[] bArr) {
            this.f714_a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static int m562_a(InputStream inputStream) {
        int i;
        int i2;
        byte[] bArrM429_a = null;
        try {
            if (inputStream.skip(2L) != 2) {
                int i3 = _ay.f324_a;
                return 0;
            }
            while ((inputStream.read() & 255) == 255 && (i2 = inputStream.read() & 255) != 218 && i2 != 217) {
                i = ((255 & inputStream.read()) | ((inputStream.read() << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) - 2;
                if (i2 == 225) {
                    break;
                }
                long j = i;
                long j2 = 0;
                if (j >= 0) {
                    long j3 = j;
                    while (j3 > 0) {
                        long jSkip = inputStream.skip(j3);
                        if (jSkip <= 0) {
                            if (inputStream.read() == -1) {
                                break;
                            }
                            jSkip = 1;
                        }
                        j3 -= jSkip;
                    }
                    j2 = j - j3;
                }
                if (j2 != j) {
                    break;
                }
            }
            i = -1;
            if (i == -1) {
                int i4 = _ay.f324_a;
                return 0;
            }
            bArrM429_a = _ay.m429_a(i);
            int i5 = i;
            while (i5 > 0) {
                int i6 = inputStream.read(bArrM429_a, i - i5, i5);
                if (i6 == -1) {
                    break;
                }
                i5 -= i6;
            }
            if (i5 != 0) {
                return 0;
            }
            if (i > 6) {
                for (int i7 = 0; i7 < 6; i7++) {
                    if (bArrM429_a[i7] == f712_a[i7]) {
                    }
                }
                return m561_a(new C1499_a(i, bArrM429_a));
            }
            return 0;
        } finally {
            _ay.m427_a(bArrM429_a);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static int m561_a(C1499_a c1499_a) {
        int i;
        int i2;
        c1499_a.f714_a.order((c1499_a.f714_a.remaining() - 6 < 2 || c1499_a.f714_a.getShort(6) != 18761) ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        int i3 = c1499_a.f714_a.remaining() - 10 >= 4 ? c1499_a.f714_a.getInt(10) : -1;
        int i4 = i3 + 6;
        short s = c1499_a.f714_a.remaining() - i4 >= 2 ? c1499_a.f714_a.getShort(i4) : (short) -1;
        for (int i5 = 0; i5 < s; i5++) {
            int i6 = (i5 * 12) + i3 + 8;
            if (c1499_a.f714_a.remaining() - i6 >= 2 && c1499_a.f714_a.getShort(i6) == 274) {
                int i7 = i6 + 2;
                short s2 = c1499_a.f714_a.remaining() - i7 >= 2 ? c1499_a.f714_a.getShort(i7) : (short) -1;
                if (s2 >= 1 && s2 <= 12) {
                    int i8 = i6 + 4;
                    int i9 = c1499_a.f714_a.remaining() - i8 >= 4 ? c1499_a.f714_a.getInt(i8) : -1;
                    if (i9 >= 0 && (i = i9 + f713_b[s2]) <= 4 && (i2 = i6 + 8) >= 0 && i2 <= c1499_a.f714_a.remaining() && i >= 0 && i + i2 <= c1499_a.f714_a.remaining()) {
                        if (c1499_a.f714_a.remaining() - i2 >= 2) {
                            return c1499_a.f714_a.getShort(i2);
                        }
                        return -1;
                    }
                }
            }
        }
        return -1;
    }
}
