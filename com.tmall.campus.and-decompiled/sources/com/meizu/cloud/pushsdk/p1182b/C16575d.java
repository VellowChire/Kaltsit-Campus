package com.meizu.cloud.pushsdk.p1182b;

import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16575d {

    /* JADX INFO: renamed from: a */
    public static final char[] f61583a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: b */
    public static final char f61584b = (char) Integer.parseInt("00000011", 2);

    /* JADX INFO: renamed from: c */
    public static final char f61585c = (char) Integer.parseInt("00001111", 2);

    /* JADX INFO: renamed from: d */
    public static final char f61586d = (char) Integer.parseInt("00111111", 2);

    /* JADX INFO: renamed from: e */
    public final String f61587e;

    /* JADX INFO: renamed from: f */
    public char[] f61588f;

    /* JADX INFO: renamed from: g */
    public int f61589g = 0;

    public C16575d(String str) {
        this.f61587e = str;
        m72435a();
    }

    /* JADX INFO: renamed from: a */
    public String m72434a(byte[] bArr) {
        String str;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder(((bArr.length + 2) / 3) * 4);
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = bArr[i] & 255;
            if (i2 == length) {
                sb.append(this.f61588f[i3 >>> 2]);
                sb.append(this.f61588f[(f61584b & i3) << 4]);
                str = "==";
            } else {
                int i4 = i + 2;
                int i5 = bArr[i2] & 255;
                if (i4 == length) {
                    sb.append(this.f61588f[i3 >>> 2]);
                    sb.append(this.f61588f[((f61584b & i3) << 4) | (i5 >>> 4)]);
                    sb.append(this.f61588f[(f61585c & i5) << 2]);
                    str = "=";
                } else {
                    i += 3;
                    int i6 = bArr[i4] & 255;
                    sb.append(this.f61588f[i3 >>> 2]);
                    sb.append(this.f61588f[((i3 & f61584b) << 4) | (i5 >>> 4)]);
                    sb.append(this.f61588f[((i5 & f61585c) << 2) | (i6 >>> 6)]);
                    sb.append(this.f61588f[f61586d & i6]);
                }
            }
            sb.append(str);
            break;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m72435a() {
        char[] cArr = new char[f61583a.length];
        int i = 0;
        this.f61589g = this.f61587e.charAt(0) % '\r';
        while (true) {
            char[] cArr2 = f61583a;
            if (i >= cArr2.length) {
                this.f61588f = cArr;
                return;
            } else {
                cArr[i] = cArr2[(this.f61589g + i) % cArr2.length];
                i++;
            }
        }
    }
}
