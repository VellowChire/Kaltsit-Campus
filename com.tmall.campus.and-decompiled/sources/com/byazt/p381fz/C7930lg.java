package com.byazt.p381fz;

import android.content.pm.Signature;
import android.util.ArraySet;
import androidx.annotation.Nullable;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10888dt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.fz.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, 68})
public final class C7930lg {

    /* JADX INFO: renamed from: vf */
    public static final C7930lg f33999vf = new C7930lg(null, 0, null, null, null);

    /* JADX INFO: renamed from: a */
    @Nullable
    public final Signature[] f34000a;

    /* JADX INFO: renamed from: dt */
    @Nullable
    public final ArraySet<PublicKey> f34001dt;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final Signature[] f34002i;

    /* JADX INFO: renamed from: t */
    public final int f34003t;

    /* JADX INFO: renamed from: w */
    @Nullable
    public final int[] f34004w;

    /* JADX INFO: renamed from: vf */
    public static ArraySet<PublicKey> m35136vf(Signature[] signatureArr) throws CertificateException {
        Method method;
        ArraySet<PublicKey> arraySet = new ArraySet<>(signatureArr.length);
        for (Signature signature : signatureArr) {
            try {
                method = Signature.class.getMethod("getPublicKey", new Class[0]);
            } catch (NoSuchMethodException e) {
                C7565w.m32366vf(e);
                method = null;
            }
            if (method != null && method.isAccessible()) {
                try {
                    arraySet.add((PublicKey) method.invoke(signature, new Object[0]));
                } catch (IllegalAccessException e2) {
                    C7565w.m32366vf(e2);
                } catch (InvocationTargetException e3) {
                    C7565w.m32366vf(e3);
                } catch (Exception e4) {
                    C7565w.m32366vf(e4);
                }
            }
        }
        return arraySet;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m35138vf(Signature[] signatureArr, Signature[] signatureArr2) {
        return signatureArr.length == signatureArr2.length && C10888dt.m53117vf((Object[]) signatureArr, (Object[]) signatureArr2) && C10888dt.m53117vf((Object[]) signatureArr2, (Object[]) signatureArr);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m35137vf(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public C7930lg(Signature[] signatureArr, int i, ArraySet<PublicKey> arraySet, Signature[] signatureArr2, int[] iArr) {
        this.f34000a = signatureArr;
        this.f34003t = i;
        this.f34001dt = arraySet;
        this.f34002i = signatureArr2;
        this.f34004w = iArr;
    }

    public C7930lg(Signature[] signatureArr, int i, Signature[] signatureArr2, int[] iArr) throws CertificateException {
        this(signatureArr, i, m35136vf(signatureArr), signatureArr2, iArr);
    }

    public C7930lg(Signature[] signatureArr, int i) throws CertificateException {
        this(signatureArr, i, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7930lg)) {
            return false;
        }
        C7930lg c7930lg = (C7930lg) obj;
        if (this.f34003t != c7930lg.f34003t || !m35138vf(this.f34000a, c7930lg.f34000a)) {
            return false;
        }
        ArraySet<PublicKey> arraySet = this.f34001dt;
        if (arraySet != null) {
            if (!arraySet.equals(c7930lg.f34001dt)) {
                return false;
            }
        } else if (c7930lg.f34001dt != null) {
            return false;
        }
        return Arrays.equals(this.f34002i, c7930lg.f34002i) && Arrays.equals(this.f34004w, c7930lg.f34004w);
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.f34000a) * 31) + this.f34003t) * 31;
        ArraySet<PublicKey> arraySet = this.f34001dt;
        return ((((iHashCode + (arraySet != null ? arraySet.hashCode() : 0)) * 31) + Arrays.hashCode(this.f34002i)) * 31) + Arrays.hashCode(this.f34004w);
    }
}
