package com.byazt.p381fz;

import android.content.pm.Signature;
import androidx.annotation.RequiresApi;
import com.byazt.abs.C6958vf;
import com.byazt.p335du.C7565w;
import com.byazt.p381fz.C7933t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;

/* JADX INFO: renamed from: com.byazt.fz.dt */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 21)
@InterfaceC10114vf(m49241vf = {0, 1, 735, 71})
public class C7922dt {
    /* JADX INFO: renamed from: vf */
    public static C7930lg m35129vf(String str, int i) throws Throwable {
        int[] iArr;
        if (i > 3) {
            throw new C7921cz(4, "No signature found in package of version " + i + " or newer for package " + str);
        }
        RandomAccessFile randomAccessFile = null;
        Signature[] signatureArr = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, C13009t.f54750k);
                try {
                    try {
                        C7936w.m35192vf(str, randomAccessFile2, -262969152, 1896449818);
                        try {
                            try {
                                C7933t.t tVarM35157vf = C7933t.m35157vf(randomAccessFile2, str);
                                Signature[] signatureArrM35130vf = m35130vf(new Certificate[][]{tVarM35157vf.f34019vf});
                                C7933t.a aVar = tVarM35157vf.f34017a;
                                if (aVar != null) {
                                    int size = aVar.f34016vf.size();
                                    Signature[] signatureArr2 = new Signature[size];
                                    iArr = new int[tVarM35157vf.f34017a.f34015a.size()];
                                    for (int i2 = 0; i2 < size; i2++) {
                                        signatureArr2[i2] = new Signature(tVarM35157vf.f34017a.f34016vf.get(i2).getEncoded());
                                        iArr[i2] = tVarM35157vf.f34017a.f34015a.get(i2).intValue();
                                    }
                                    signatureArr = signatureArr2;
                                } else {
                                    iArr = null;
                                }
                                C7930lg c7930lg = new C7930lg(signatureArrM35130vf, 3, signatureArr, iArr);
                                try {
                                    randomAccessFile2.close();
                                } catch (Exception unused) {
                                }
                                return c7930lg;
                            } catch (C7925h e) {
                                if (i >= 3) {
                                    throw new C7921cz(4, "No APK Signature Scheme v3 signature in package ".concat(String.valueOf(str)), e);
                                }
                                if (i > 2) {
                                    throw new C7921cz(4, "No signature found in package of version " + i + " or newer for package " + str);
                                }
                                try {
                                    try {
                                        C7930lg c7930lg2 = new C7930lg(m35130vf(C7920a.m35128vf(randomAccessFile2, str)), 2);
                                        try {
                                            randomAccessFile2.close();
                                        } catch (Exception unused2) {
                                        }
                                        return c7930lg2;
                                    } catch (C7925h e2) {
                                        if (i >= 2) {
                                            throw new C7921cz(4, "No APK Signature Scheme v2 signature in package ".concat(String.valueOf(str)), e2);
                                        }
                                        if (i <= 1) {
                                            C7930lg c7930lgM35172vf = C7935vf.m35172vf(str, true);
                                            try {
                                                randomAccessFile2.close();
                                            } catch (Exception unused3) {
                                            }
                                            return c7930lgM35172vf;
                                        }
                                        throw new C7921cz(4, "No signature found in package of version " + i + " or newer for package " + str);
                                    }
                                } catch (Exception e3) {
                                    throw new C7921cz(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v2", e3);
                                }
                            }
                        } catch (Exception e4) {
                            throw new C7921cz(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v3", e4);
                        }
                    } catch (Exception e5) {
                        throw new C7921cz(4, "Failed to collect certificates from " + str + " when findSignatureInfo at once", e5);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused5) {
            throw new C7921cz(6, "failed to read apk file, minSignatureSchemeVersion : " + i + ", apkPath : " + str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Signature[] m35130vf(Certificate[][] certificateArr) throws CertificateEncodingException {
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            if (C10890g.m53134t()) {
                Constructor constructorM26511vf = C6958vf.m26511vf((Class<?>) Signature.class, (Class<?>[]) new Class[]{Certificate[].class});
                if (constructorM26511vf != null) {
                    constructorM26511vf.setAccessible(true);
                }
                if (constructorM26511vf != null && constructorM26511vf.isAccessible()) {
                    try {
                        signatureArr[i] = (Signature) constructorM26511vf.newInstance(certificateArr[i]);
                    } catch (IllegalAccessException e) {
                        C7565w.m32366vf(e);
                    } catch (InstantiationException e2) {
                        C7565w.m32366vf(e2);
                    } catch (InvocationTargetException e3) {
                        C7565w.m32366vf(e3);
                    }
                }
            } else {
                signatureArr[i] = new Signature(certificateArr[i][0].getEncoded());
            }
        }
        return signatureArr;
    }
}
