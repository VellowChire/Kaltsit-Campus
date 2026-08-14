package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.col.p094s.C4209dl;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.s.ec */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4226ec {
    /* JADX INFO: renamed from: a */
    public static void m6545a(Context context, C4220dw c4220dw, String str, int i, int i2, String str2) {
        c4220dw.f8880a = C4195cy.m6310c(context, str);
        c4220dw.f8883d = i;
        c4220dw.f8881b = i2;
        c4220dw.f8882c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C4220dw m6541a(WeakReference<C4220dw> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new C4220dw());
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6546a(C4209dl c4209dl, String str) {
        C4209dl.b bVarM6373a;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            bVarM6373a = c4209dl.m6373a(str);
            if (bVarM6373a == null) {
                if (bVarM6373a != null) {
                    try {
                        bVarM6373a.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return bArr;
            }
            try {
                InputStream inputStreamM6395a = bVarM6373a.m6395a();
                if (inputStreamM6395a == null) {
                    if (inputStreamM6395a != null) {
                        try {
                            inputStreamM6395a.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    try {
                        bVarM6373a.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    return bArr;
                }
                bArr = new byte[inputStreamM6395a.available()];
                inputStreamM6395a.read(bArr);
                try {
                    inputStreamM6395a.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    bVarM6373a.close();
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                return bArr;
            } catch (Throwable th6) {
                th = th6;
                try {
                    C4198da.m6321c(th, "sui", "rdS");
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    if (bVarM6373a != null) {
                        try {
                            bVarM6373a.close();
                        } catch (Throwable th8) {
                            th8.printStackTrace();
                        }
                    }
                    return bArr;
                } finally {
                }
            }
        } catch (Throwable th9) {
            th = th9;
            bVarM6373a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6542a() {
        return C4174cd.m6148a(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static String m6543a(Context context, C4173cc c4173cc) {
        StringBuilder sb = new StringBuilder();
        try {
            String strM6033f = C4165bv.m6033f(context);
            sb.append("\"sim\":\"");
            sb.append(strM6033f);
            sb.append("\",\"sdkversion\":\"");
            sb.append(c4173cc.m6132d());
            sb.append("\",\"product\":\"");
            sb.append(c4173cc.m6130b());
            sb.append("\",\"ed\":\"");
            sb.append(c4173cc.m6133e());
            sb.append("\",\"nt\":\"");
            sb.append(C4165bv.m6028d(context));
            sb.append("\",\"np\":\"");
            sb.append(C4165bv.m6024b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(C4165bv.m6027c(context));
            sb.append("\",\"ant\":\"");
            sb.append(C4165bv.m6030e(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m6544a(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}
