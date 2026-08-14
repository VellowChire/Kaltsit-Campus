package p007cj.mobile;

import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class _lk {

    /* JADX INFO: renamed from: _a */
    public static final char[] f1796_a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: _b */
    public static final char[] f1797_b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};

    /* JADX INFO: renamed from: _c */
    public static final int[] f1798_c;

    /* JADX INFO: renamed from: _d */
    public static final int[] f1799_d;

    /* JADX INFO: renamed from: _e */
    public static final _lk f1800_e;

    static {
        int[] iArr = new int[256];
        f1798_c = iArr;
        Arrays.fill(iArr, -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            char[] cArr = f1796_a;
            if (i2 >= 64) {
                break;
            }
            f1798_c[cArr[i2]] = i2;
            i2++;
        }
        f1798_c[61] = -2;
        int[] iArr2 = new int[256];
        f1799_d = iArr2;
        Arrays.fill(iArr2, -1);
        while (true) {
            char[] cArr2 = f1797_b;
            if (i >= 64) {
                f1799_d[61] = -2;
                f1800_e = new _lk();
                return;
            } else {
                f1799_d[cArr2[i]] = i;
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        if (r9 != 18) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        if (r9 != 6) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        r3[r10] = (byte) (r8 >> 16);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00aa, code lost:
    
        if (r9 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        r15 = r10 + 1;
        r3[r10] = (byte) (r8 >> 16);
        r10 = r10 + 2;
        r3[r15] = (byte) (r8 >> 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
    
        if (r9 == 12) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bf, code lost:
    
        if (r7 < r4) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c1, code lost:
    
        if (r10 == r0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
    
        return java.util.Arrays.copyOf(r3, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        throw new java.lang.IllegalArgumentException("Input byte array has incorrect ending byte at " + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e6, code lost:
    
        throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
    
        return r3;
     */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m890_a(String str) {
        int i;
        int i2;
        byte[] bytes = str.getBytes(Charset.forName("ISO-8859-1"));
        int length = bytes.length;
        if (length == 0) {
            i = 0;
        } else {
            int i3 = 2;
            if (length < 2) {
                throw new IllegalArgumentException("Input byte[] should at least have 2 bytes for base64 bytes");
            }
            if (bytes[length - 1] != 61) {
                i3 = 0;
            } else if (bytes[length - 2] != 61) {
                i3 = 1;
            }
            if (i3 == 0 && (i2 = length & 3) != 0) {
                i3 = 4 - i2;
            }
            i = (((length + 3) / 4) * 3) - i3;
        }
        byte[] bArr = new byte[i];
        int length2 = bytes.length;
        int[] iArr = f1798_c;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 18;
        while (true) {
            if (i4 >= length2) {
                break;
            }
            int i8 = i4 + 1;
            int i9 = iArr[bytes[i4] & 255];
            if (i9 >= 0) {
                i5 |= i9 << i7;
                i7 -= 6;
                if (i7 < 0) {
                    bArr[i6] = (byte) (i5 >> 16);
                    int i10 = i6 + 2;
                    bArr[i6 + 1] = (byte) (i5 >> 8);
                    i6 += 3;
                    bArr[i10] = (byte) i5;
                    i5 = 0;
                    i7 = 18;
                }
                i4 = i8;
            } else {
                if (i9 != -2) {
                    StringBuilder sbM779_a = _ib.m779_a("Illegal base64 character ");
                    sbM779_a.append(Integer.toString(bytes[i4], 16));
                    throw new IllegalArgumentException(sbM779_a.toString());
                }
                if (i7 == 6) {
                    if (i8 != length2) {
                        i4 += 2;
                        if (bytes[i8] == 61) {
                        }
                    }
                    throw new IllegalArgumentException("Input byte array has wrong 4-byte ending unit");
                }
                i4 = i8;
            }
        }
    }
}
