package com.baidu.oauth.sdkbqt.p233a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import android.util.Base64;
import android.view.inputmethod.InputMethodManager;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.baidu.passbqt.common.SecurityUtil;
import java.security.MessageDigest;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5835h {
    /* JADX INFO: renamed from: a */
    public static String m18735a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr.length <= 0) {
                return "";
            }
            return SecurityUtil.m18851a(signatureArr[0].toByteArray(), false);
        } catch (Throwable th) {
            C5832d.m18730a(th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18738a(byte[] bArr, boolean z) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return z ? sb.toString() : sb.toString().toUpperCase();
        } catch (Exception e) {
            C5832d.m18730a(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18745b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr.length <= 0) {
                return "";
            }
            return m18738a(signatureArr[0].toByteArray(), false);
        } catch (Throwable th) {
            C5832d.m18730a(th);
            return "";
        }
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: a */
    public static void m18740a(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (!inputMethodManager.isActive() || activity.getCurrentFocus() == null || activity.getCurrentFocus().getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18742a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
        } catch (Throwable th) {
            C5832d.m18730a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18736a(HashMap<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (sb.length() != 0) {
                    sb.append("&");
                }
                sb.append(str);
                sb.append("=");
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m18741a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: a */
    public static boolean m18743a(String str, Context context) {
        try {
            return context.checkSelfPermission(str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m18739a(String str) {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        if (str.contains("?")) {
            try {
                str = str.substring(str.indexOf("?") + 1, str.length());
            } catch (Exception e) {
                C5832d.m18730a(e);
            }
        }
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static String m18744b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable th) {
            C5832d.m18730a(th);
            return "0";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18747c(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18746b(String str) {
        return new String(Base64.decode(str, 0));
    }

    /* JADX INFO: renamed from: a */
    public static String m18737a(byte[] bArr) {
        int i;
        StringBuilder sb = new StringBuilder();
        int length = bArr.length * 8;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        byte b = 0;
        int i5 = 6;
        while (true) {
            if (i2 > 0 && i5 > 0) {
                int i6 = (bArr[i3] & 255) << i5;
                int i7 = 8 - i5;
                b = (byte) (((byte) (i6 | ((bArr[i3 + 1] & 255) >> i7))) & InterfaceC5106c.f17082c);
                i5 = 6 - i7;
                i2 = i7;
            } else if (i2 == 0) {
                b = (byte) ((bArr[i3] & 255) >> (8 - i5));
                i2 = 2;
                i5 = 4;
            } else if (i5 == 0) {
                b = (byte) (bArr[i3] & InterfaceC5106c.f17082c);
                i2 = 0;
                i5 = 6;
            }
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(b));
            i4 += 6;
            int i8 = i4 / 8;
            i = length - i4;
            if (i < 6) {
                break;
            }
            i3 = i8;
        }
        if (i > 0) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((byte) ((bArr[bArr.length - 1] << (6 - i)) & 63)));
        }
        int i9 = length % 3;
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append("=");
        }
        return sb.toString();
    }
}
