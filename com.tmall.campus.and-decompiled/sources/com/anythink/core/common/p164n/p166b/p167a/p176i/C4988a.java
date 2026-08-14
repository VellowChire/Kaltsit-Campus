package com.anythink.core.common.p164n.p166b.p167a.p176i;

import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.C5046l;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.i.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4988a {

    /* JADX INFO: renamed from: a */
    public static final String f15996a = "publicsuffixes.gz";

    /* JADX INFO: renamed from: e */
    private static final byte f16000e = 33;

    /* JADX INFO: renamed from: g */
    private final AtomicBoolean f16002g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h */
    private final CountDownLatch f16003h = new CountDownLatch(1);

    /* JADX INFO: renamed from: i */
    private byte[] f16004i;

    /* JADX INFO: renamed from: j */
    private byte[] f16005j;

    /* JADX INFO: renamed from: b */
    private static final byte[] f15997b = {42};

    /* JADX INFO: renamed from: c */
    private static final String[] f15998c = new String[0];

    /* JADX INFO: renamed from: d */
    private static final String[] f15999d = {AtomString.ATOM__star_};

    /* JADX INFO: renamed from: f */
    private static final C4988a f16001f = new C4988a();

    /* JADX INFO: renamed from: a */
    public static C4988a m12426a() {
        return f16001f;
    }

    /* JADX INFO: renamed from: a */
    public final String m12432a(String str) {
        int length;
        int length2;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrM12429a = m12429a(strArrSplit);
        if (strArrSplit.length == strArrM12429a.length && strArrM12429a[0].charAt(0) != '!') {
            return null;
        }
        if (strArrM12429a[0].charAt(0) == '!') {
            length = strArrSplit.length;
            length2 = strArrM12429a.length;
        } else {
            length = strArrSplit.length;
            length2 = strArrM12429a.length + 1;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = str.split("\\.");
        for (int i = length - length2; i < strArrSplit2.length; i++) {
            sb.append(strArrSplit2[i]);
            sb.append('.');
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private String[] m12429a(String[] strArr) {
        String str;
        String strM12427a;
        String strM12427a2;
        String[] strArrSplit;
        String[] strArrSplit2;
        int i = 0;
        if (this.f16002g.get() || !this.f16002g.compareAndSet(false, true)) {
            try {
                this.f16003h.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        try {
                            m12431c();
                            break;
                        } finally {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } catch (IOException e) {
                        C4986c.m12420e().mo12403a(5, "Failed to read public suffix list", e);
                        if (z) {
                        }
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z = true;
                }
            }
        }
        synchronized (this) {
            if (this.f16004i == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(StandardCharsets.UTF_8);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                strM12427a = null;
                break;
            }
            strM12427a = m12427a(this.f16004i, bArr, i3);
            if (strM12427a != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = f15997b;
                strM12427a2 = m12427a(this.f16004i, bArr2, i4);
                if (strM12427a2 != null) {
                    break;
                }
            }
            strM12427a2 = null;
        } else {
            strM12427a2 = null;
        }
        if (strM12427a2 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String strM12427a3 = m12427a(this.f16005j, bArr, i);
                if (strM12427a3 != null) {
                    str = strM12427a3;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return "!".concat(str).split("\\.");
        }
        if (strM12427a == null && strM12427a2 == null) {
            return f15999d;
        }
        if (strM12427a != null) {
            strArrSplit = strM12427a.split("\\.");
        } else {
            strArrSplit = f15998c;
        }
        if (strM12427a2 != null) {
            strArrSplit2 = strM12427a2.split("\\.");
        } else {
            strArrSplit2 = f15998c;
        }
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    /* JADX INFO: renamed from: a */
    private static String m12427a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 >= 0 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    z = z2;
                    i3 = bArr2[i10][i11] & 255;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, StandardCharsets.UTF_8);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m12430b() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m12431c();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C4986c.m12420e().mo12403a(5, "Failed to read public suffix list", e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m12431c() {
        InputStream resourceAsStream = C4988a.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        InterfaceC5039e interfaceC5039eM13228a = C5048n.m13228a(new C5046l(C5048n.m13234a(resourceAsStream)));
        try {
            byte[] bArr = new byte[interfaceC5039eM13228a.mo13127m()];
            interfaceC5039eM13228a.mo13090b(bArr);
            byte[] bArr2 = new byte[interfaceC5039eM13228a.mo13127m()];
            interfaceC5039eM13228a.mo13090b(bArr2);
            interfaceC5039eM13228a.close();
            synchronized (this) {
                this.f16004i = bArr;
                this.f16005j = bArr2;
            }
            this.f16003h.countDown();
        } catch (Throwable th) {
            try {
                interfaceC5039eM13228a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12428a(byte[] bArr, byte[] bArr2) {
        this.f16004i = bArr;
        this.f16005j = bArr2;
        this.f16002g.set(true);
        this.f16003h.countDown();
    }
}
