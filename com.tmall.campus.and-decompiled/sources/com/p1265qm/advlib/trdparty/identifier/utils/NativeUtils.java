package com.p1265qm.advlib.trdparty.identifier.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class NativeUtils {

    /* JADX INFO: renamed from: a */
    public static String f64473a = null;

    /* JADX INFO: renamed from: b */
    public static String f64474b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f64475c = true;

    static {
        try {
            System.loadLibrary("Inno");
            f64475c = true;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            f64475c = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m75932a(String str, int i) {
        try {
            if (!f64475c) {
                return new byte[0];
            }
            int i2 = !AppInfomation.m75873a() ? 1 : 0;
            if (i == 98) {
                return encode(str, C17350a.m75827q(), i, i2);
            }
            if (str.length() > 5000) {
                try {
                    String str2 = C17346c.m75777k().getFilesDir().getAbsolutePath() + "/inno_java";
                    C17371a.m76057a(str2, str);
                    str = str2;
                } catch (Throwable th) {
                    C17373a.m76069a(th);
                }
            }
            return encode(str, C17350a.m75827q(), i, i2);
        } catch (Throwable th2) {
            throw new IOException(th2);
        }
    }

    private static native byte[] a2dJni(byte[] bArr);

    /* JADX INFO: renamed from: b */
    public static String m75934b() {
        String str;
        String strM75929a = "";
        try {
            Context contextM75777k = C17346c.m75777k();
            if (contextM75777k != null) {
                str = AppInfomation.m75871a(contextM75777k) + AppInfomation.m75894k(contextM75777k);
            } else {
                str = "";
            }
            if (f64475c) {
                strM75929a = str.length() > 20 ? m75929a(C17369o.m76036a(), C17369o.m76039a(str)) : m75929a(C17369o.m76036a(), "");
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return !C17371a.m76059b(strM75929a) ? C17360f.m75981a() : strM75929a;
    }

    /* JADX INFO: renamed from: c */
    public static String m75938c(String str) {
        return !f64475c ? "" : getacid2uuid(Base64.decode(str, 8));
    }

    private static native int checkcuid(String str);

    private static native byte[] d2aJni(byte[] bArr);

    private static native byte[] encode(String str, String str2, int i, int i2);

    private static native byte[] genShortId(String str, int i);

    private static native String getacid2uuid(byte[] bArr);

    private static native String getluid(String str);

    private static native byte[] getrid(long j, String str, String str2, long j2, String str3);

    private static native String getuuid(String str, String str2, int i);

    private static native int inittable();

    private static native String sign(byte[] bArr, String str, String str2);

    /* JADX INFO: renamed from: c */
    public static int m75937c() {
        try {
            if (f64475c) {
                return inittable();
            }
            return -1;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m75936b(byte[] bArr) {
        try {
            if (f64475c) {
                return d2aJni(bArr);
            }
            return null;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3 A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:3:0x0002, B:6:0x000c, B:26:0x0052, B:28:0x005a, B:35:0x0069, B:37:0x006f, B:39:0x0078, B:41:0x0081, B:43:0x0089, B:45:0x0091, B:47:0x0099, B:49:0x00a1, B:51:0x00a9, B:57:0x00b7, B:63:0x0105, B:65:0x010b, B:66:0x0124, B:68:0x0128, B:70:0x0130, B:72:0x0208, B:74:0x020c, B:76:0x0212, B:78:0x021f, B:80:0x0223, B:59:0x00d3, B:61:0x00ec, B:25:0x004c), top: B:87:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010b A[Catch: all -> 0x0065, TryCatch #1 {all -> 0x0065, blocks: (B:3:0x0002, B:6:0x000c, B:26:0x0052, B:28:0x005a, B:35:0x0069, B:37:0x006f, B:39:0x0078, B:41:0x0081, B:43:0x0089, B:45:0x0091, B:47:0x0099, B:49:0x00a1, B:51:0x00a9, B:57:0x00b7, B:63:0x0105, B:65:0x010b, B:66:0x0124, B:68:0x0128, B:70:0x0130, B:72:0x0208, B:74:0x020c, B:76:0x0212, B:78:0x021f, B:80:0x0223, B:59:0x00d3, B:61:0x00ec, B:25:0x004c), top: B:87:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0223 A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #1 {all -> 0x0065, blocks: (B:3:0x0002, B:6:0x000c, B:26:0x0052, B:28:0x005a, B:35:0x0069, B:37:0x006f, B:39:0x0078, B:41:0x0081, B:43:0x0089, B:45:0x0091, B:47:0x0099, B:49:0x00a1, B:51:0x00a9, B:57:0x00b7, B:63:0x0105, B:65:0x010b, B:66:0x0124, B:68:0x0128, B:70:0x0130, B:72:0x0208, B:74:0x020c, B:76:0x0212, B:78:0x021f, B:80:0x0223, B:59:0x00d3, B:61:0x00ec, B:25:0x004c), top: B:87:0x0002 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m75927a() {
        String str;
        String strM75871a;
        String str2;
        String strM75894k;
        String strM75916v;
        boolean z;
        boolean z2;
        try {
            Context contextM75777k = C17346c.m75777k();
            if (contextM75777k != null) {
                String lowerCase = Build.BRAND.toLowerCase();
                String lowerCase2 = Build.MODEL.toLowerCase();
                String str3 = null;
                try {
                    strM75894k = AppInfomation.m75894k(contextM75777k);
                    try {
                        strM75871a = AppInfomation.m75871a(contextM75777k);
                    } catch (Throwable th) {
                        th = th;
                        strM75871a = null;
                        str3 = strM75894k;
                        str2 = strM75871a;
                        C17373a.m76069a(th);
                        String str4 = str2;
                        strM75894k = str3;
                        strM75916v = str4;
                        z = true;
                        if (TextUtils.isEmpty(strM75894k)) {
                            if (!TextUtils.isEmpty(strM75916v)) {
                                z = false;
                            }
                            if (z2) {
                                if (z2) {
                                }
                                if (str.length() < 15) {
                                }
                                if (f64475c) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(f64473a);
                                    sb.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75894k + strM75916v + lowerCase + lowerCase2)));
                                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                                    f64473a = sb.toString();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(f64473a);
                                    sb2.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75894k + lowerCase + lowerCase2)));
                                    sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                                    f64473a = sb2.toString();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(f64473a);
                                    sb3.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75916v + lowerCase + lowerCase2)));
                                    sb3.append(SymbolExpUtil.SYMBOL_COMMA);
                                    f64473a = sb3.toString();
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(f64473a);
                                    sb4.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75871a + strM75894k + lowerCase + lowerCase2)));
                                    sb4.append(SymbolExpUtil.SYMBOL_COMMA);
                                    f64473a = sb4.toString();
                                }
                                if (!f64475c) {
                                }
                                if (f64475c) {
                                }
                            }
                        }
                        f64474b = "exception";
                        return C17360f.m75981a();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    strM75871a = null;
                }
                try {
                    strM75916v = AppInfomation.m75916v();
                    if (strM75894k != null) {
                        strM75894k = strM75894k.toLowerCase();
                    }
                    if (strM75871a != null) {
                        strM75871a = strM75871a.toLowerCase();
                    }
                    if (strM75916v != null) {
                        strM75916v = strM75916v.toLowerCase().replaceAll(SymbolExpUtil.SYMBOL_COLON, "");
                    }
                } catch (Throwable th3) {
                    th = th3;
                    String str5 = strM75894k;
                    str2 = null;
                    str3 = str5;
                    C17373a.m76069a(th);
                    String str42 = str2;
                    strM75894k = str3;
                    strM75916v = str42;
                }
                z = true;
                z2 = !TextUtils.isEmpty(strM75894k) || "0123456789abcdef".equals(strM75894k);
                if (!TextUtils.isEmpty(strM75916v) && !"网络出错，请检查网络".equals(strM75916v) && !"unknown".equals(strM75916v) && !"000000000000".equals(strM75916v) && !"112233445566".equals(strM75916v) && !"00904c112233".equals(strM75916v) && !"580203040506".equals(strM75916v) && !"020000000000".equals(strM75916v) && !"ffffffffffff".equals(strM75916v)) {
                    z = false;
                }
                if (z2 && !z) {
                    str = strM75894k + strM75916v + lowerCase + lowerCase2;
                    f64474b = "did+mac";
                } else if (z2) {
                    str = strM75894k + lowerCase + lowerCase2;
                    f64474b = "did";
                } else if (z) {
                    str = "";
                } else {
                    str = strM75916v + lowerCase + lowerCase2;
                    f64474b = "mac";
                }
                if (str.length() < 15) {
                    str = strM75871a + strM75894k + lowerCase + lowerCase2;
                    f64474b = "aid+did";
                }
                if (f64475c && TextUtils.isEmpty(f64473a)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(f64473a);
                    sb5.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75894k + strM75916v + lowerCase + lowerCase2)));
                    sb5.append(SymbolExpUtil.SYMBOL_COMMA);
                    f64473a = sb5.toString();
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(f64473a);
                    sb22.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75894k + lowerCase + lowerCase2)));
                    sb22.append(SymbolExpUtil.SYMBOL_COMMA);
                    f64473a = sb22.toString();
                    StringBuilder sb32 = new StringBuilder();
                    sb32.append(f64473a);
                    sb32.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75916v + lowerCase + lowerCase2)));
                    sb32.append(SymbolExpUtil.SYMBOL_COMMA);
                    f64473a = sb32.toString();
                    StringBuilder sb42 = new StringBuilder();
                    sb42.append(f64473a);
                    sb42.append(m75929a(C17369o.m76036a(), C17369o.m76039a(strM75871a + strM75894k + lowerCase + lowerCase2)));
                    sb42.append(SymbolExpUtil.SYMBOL_COMMA);
                    f64473a = sb42.toString();
                }
            } else {
                str = "";
            }
        } catch (Throwable th4) {
            C17373a.m76069a(th4);
        }
        if (!f64475c && str.length() > 15) {
            return m75929a(C17369o.m76036a(), C17369o.m76039a(str));
        }
        if (f64475c) {
            f64474b = AtomString.ATOM_EXT_random;
            return m75929a(C17369o.m76036a(), "");
        }
        f64474b = "exception";
        return C17360f.m75981a();
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m75935b(String str) {
        try {
            if (f64475c) {
                return genShortId(str, !AppInfomation.m75873a() ? 1 : 0);
            }
            return null;
        } catch (Exception e) {
            C17373a.m76069a((Throwable) e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m75928a(Context context) {
        try {
            if (f64475c) {
                return getluid(AppInfomation.m75871a(context) + "$$$" + AppInfomation.m75894k(context));
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return C17360f.m75981a();
    }

    /* JADX INFO: renamed from: a */
    public static String m75930a(byte[] bArr, String str, String str2) {
        try {
            return f64475c ? sign(bArr, str, str2) : "";
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m75931a(long j, String str, String str2, long j2, String str3) {
        try {
            if (f64475c) {
                return getrid(j, str, str2, j2, str3);
            }
            return null;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m75933a(byte[] bArr) {
        try {
            if (f64475c) {
                return a2dJni(bArr);
            }
            return null;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m75926a(String str) {
        try {
            if (f64475c) {
                return checkcuid(str);
            }
            return -1;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m75929a(String str, String str2) {
        return getuuid(str, str2, !AppInfomation.m75873a() ? 1 : 0);
    }
}
