package com.unionpay.utils;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.MessageDigest;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class UPUtils {
    /* JADX INFO: renamed from: a */
    public static String m83251a(int i) {
        try {
            return m83256a(forUrl(i, true));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m83252a(int i, String str) {
        try {
            return m83256a(forConfig(i, str));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m83253a(Context context, String str) {
        if (context == null) {
            return null;
        }
        String strM83260b = m83260b(context.getSharedPreferences("UnionPayPluginEx.pref", 0).getString(str, ""), ("0000000023456789abcdef12123456786789abcd").substring(0, 32));
        return (strM83260b != null && strM83260b.endsWith("00000000")) ? strM83260b.substring(0, strM83260b.length() - 8) : "";
    }

    /* JADX INFO: renamed from: a */
    public static String m83254a(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.reset();
            messageDigest.update(bytes);
            return C23891a.m83264a(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m83255a(String str, String str2) {
        try {
            return C23891a.m83264a(C23894d.m83290a(C23891a.m83265a(str2), str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m83256a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception unused) {
            C23900j.m83306c("uppay", "convert byteMsg to utf-8 String error!!!!");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83257a(Context context, String str, String str2) {
        if (context != null) {
            String strM83255a = m83255a(str + "00000000", ("0000000023456789abcdef12123456786789abcd").substring(0, 32));
            if (strM83255a == null) {
                strM83255a = "";
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UnionPayPluginEx.pref", 0).edit();
            editorEdit.putString(str2, strM83255a);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83258b(int i) {
        try {
            return m83256a(forScanUrl(i, true));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m83259b(int i, String str) {
        try {
            return m83256a(forWap(i, str));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m83260b(String str, String str2) {
        try {
            return new String(C23894d.m83291b(C23891a.m83265a(str2), C23891a.m83265a(str)), SymbolExpUtil.CHARSET_UTF8).trim();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m83261b(Context context, String str) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("UnionPayPluginEx.pref", 0).edit();
            editorEdit.remove(str);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m83262c(int i) {
        try {
            return m83256a(forCallingAppUrl(i, true));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m83263d(int i) {
        try {
            return m83256a(forDirectAppsUrl(i, true));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static native byte[] forCallingAppUrl(int i, boolean z);

    public static native byte[] forConfig(int i, String str);

    public static native byte[] forDirectAppsUrl(int i, boolean z);

    public static native byte[] forScanUrl(int i, boolean z);

    public static native byte[] forUrl(int i, boolean z);

    public static native byte[] forWap(int i, String str);

    public static native String getIssuer(int i);

    public static native String getSubject(int i);

    public static native String getTalkingDataIdForAssist(int i);
}
