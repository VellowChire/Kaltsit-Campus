package com.byazt.p499lf;

import com.byazt.p492kw.C8735fo;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.lf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1993, 16})
public final class C8784vf {

    /* JADX INFO: renamed from: mj */
    public byte[] f38982mj;

    /* JADX INFO: renamed from: y */
    public byte[] f38984y;

    /* JADX INFO: renamed from: vf */
    public static final byte[] f38980vf = {42};

    /* JADX INFO: renamed from: a */
    public static final String[] f38977a = new String[0];

    /* JADX INFO: renamed from: t */
    public static final String[] f38979t = {AtomString.ATOM__star_};

    /* JADX INFO: renamed from: dt */
    public static final C8784vf f38978dt = new C8784vf();

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f38981i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public final CountDownLatch f38983w = new CountDownLatch(1);

    /* JADX INFO: renamed from: vf */
    public static C8784vf m40882vf() {
        return f38978dt;
    }

    /* JADX INFO: renamed from: vf */
    public String m40885vf(String str) {
        int length;
        int length2;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrM40884vf = m40884vf(strArrSplit);
        if (strArrSplit.length == strArrM40884vf.length && strArrM40884vf[0].charAt(0) != '!') {
            return null;
        }
        if (strArrM40884vf[0].charAt(0) == '!') {
            length = strArrSplit.length;
            length2 = strArrM40884vf.length;
        } else {
            length = strArrSplit.length;
            length2 = strArrM40884vf.length + 1;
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

    /* JADX INFO: renamed from: vf */
    private String[] m40884vf(String[] strArr) {
        String str;
        String strM40883vf;
        String strM40883vf2;
        int i = 0;
        if (!this.f38981i.get() && this.f38981i.compareAndSet(false, true)) {
            m40880a();
        } else {
            try {
                this.f38983w.await();
            } catch (InterruptedException unused) {
            }
        }
        synchronized (this) {
            if (this.f38982mj == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(C9649t.f43294i);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                strM40883vf = null;
                break;
            }
            strM40883vf = m40883vf(this.f38982mj, bArr, i3);
            if (strM40883vf != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = f38980vf;
                strM40883vf2 = m40883vf(this.f38982mj, bArr2, i4);
                if (strM40883vf2 != null) {
                    break;
                }
            }
            strM40883vf2 = null;
        } else {
            strM40883vf2 = null;
        }
        if (strM40883vf2 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String strM40883vf3 = m40883vf(this.f38984y, bArr, i);
                if (strM40883vf3 != null) {
                    str = strM40883vf3;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return ("!" + str).split("\\.");
        }
        if (strM40883vf == null && strM40883vf2 == null) {
            return f38979t;
        }
        String[] strArrSplit = strM40883vf != null ? strM40883vf.split("\\.") : f38977a;
        String[] strArrSplit2 = strM40883vf2 != null ? strM40883vf2.split("\\.") : f38977a;
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    /* JADX INFO: renamed from: vf */
    private static String m40883vf(byte[] bArr, byte[][] bArr2, int i) {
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
                            return new String(bArr, i7, i9, C9649t.f43294i);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m40880a() {
        boolean z = false;
        while (true) {
            try {
                try {
                    m40881t();
                    break;
                } catch (InterruptedIOException unused) {
                    z = true;
                } catch (IOException e) {
                    C10744i.m52748a().mo52758vf(5, "Failed to read public suffix list", e);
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

    /* JADX INFO: renamed from: t */
    private void m40881t() throws IOException {
        InputStream resourceAsStream = C8784vf.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        InterfaceC8738i interfaceC8738iM40578vf = C8741l.m40578vf(new C8735fo(C8741l.m40584vf(resourceAsStream)));
        try {
            byte[] bArr = new byte[interfaceC8738iM40578vf.mo40551fo()];
            interfaceC8738iM40578vf.mo40565vf(bArr);
            byte[] bArr2 = new byte[interfaceC8738iM40578vf.mo40551fo()];
            interfaceC8738iM40578vf.mo40565vf(bArr2);
            synchronized (this) {
                this.f38982mj = bArr;
                this.f38984y = bArr2;
            }
            this.f38983w.countDown();
        } finally {
            C9649t.m46157vf(interfaceC8738iM40578vf);
        }
    }
}
