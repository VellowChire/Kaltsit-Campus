package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C4009hq;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.amap.api.col.3l.ik */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4030ik {
    /* JADX INFO: renamed from: a */
    public static void m5104a(Context context, C4023id c4023id, String str, int i, int i2, String str2) {
        c4023id.f7387a = C3985gt.m4778c(context, str);
        c4023id.f7390d = i;
        c4023id.f7388b = i2;
        c4023id.f7389c = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C4023id m5099a(WeakReference<C4023id> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new C4023id());
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5105a(C4009hq c4009hq, String str) {
        C4009hq.b bVarM4924a;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            bVarM4924a = c4009hq.m4924a(str);
            if (bVarM4924a == null) {
                if (bVarM4924a != null) {
                    try {
                        bVarM4924a.close();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                return bArr;
            }
            try {
                InputStream inputStreamM4946a = bVarM4924a.m4946a();
                if (inputStreamM4946a == null) {
                    if (inputStreamM4946a != null) {
                        try {
                            inputStreamM4946a.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    try {
                        bVarM4924a.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    return bArr;
                }
                bArr = new byte[inputStreamM4946a.available()];
                inputStreamM4946a.read(bArr);
                try {
                    inputStreamM4946a.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    bVarM4924a.close();
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                return bArr;
            } catch (Throwable th6) {
                th = th6;
                try {
                    C3987gv.m4789b(th, "sui", "rdS");
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    if (bVarM4924a != null) {
                        try {
                            bVarM4924a.close();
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
            bVarM4924a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5100a() {
        return C3957fs.m4523a(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static String m5101a(Context context, C3956fr c3956fr) {
        StringBuilder sb = new StringBuilder();
        try {
            String strM4408f = C3948fj.m4408f(context);
            sb.append("\"sim\":\"");
            sb.append(strM4408f);
            sb.append("\",\"sdkversion\":\"");
            sb.append(c3956fr.m4508c());
            sb.append("\",\"product\":\"");
            sb.append(c3956fr.m4505a());
            sb.append("\",\"ed\":\"");
            sb.append(c3956fr.m4509d());
            sb.append("\",\"nt\":\"");
            sb.append(C3948fj.m4403d(context));
            sb.append("\",\"np\":\"");
            sb.append(C3948fj.m4398b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(C3948fj.m4402c(context));
            sb.append("\",\"ant\":\"");
            sb.append(C3948fj.m4405e(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m5102a(String str, String str2, int i, String str3, String str4) {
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

    /* JADX INFO: renamed from: a */
    public static String m5103a(String str, String str2, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(1);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",");
        stringBuffer.append("\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}
