package com.vivo.push.util;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.anythink.core.api.ATCountryCode;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.vivo.push.util.j */
/* JADX INFO: compiled from: Device.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24072j {

    /* JADX INFO: renamed from: a */
    public static final boolean f75812a = C24088z.m83688b("ro.vivo.product.overseas", BQCCameraParam.VALUE_NO).equals(BQCCameraParam.VALUE_YES);

    /* JADX INFO: renamed from: b */
    public static final String f75813b;

    /* JADX INFO: renamed from: c */
    public static final boolean f75814c;

    /* JADX INFO: renamed from: d */
    public static final boolean f75815d;

    /* JADX INFO: renamed from: e */
    public static final boolean f75816e;

    /* JADX INFO: renamed from: f */
    public static final boolean f75817f;

    /* JADX INFO: renamed from: g */
    public static final boolean f75818g;

    /* JADX INFO: renamed from: h */
    public static final boolean f75819h;

    /* JADX INFO: renamed from: i */
    private static Method f75820i;

    /* JADX INFO: renamed from: j */
    private static String f75821j;

    /* JADX INFO: renamed from: k */
    private static String f75822k;

    /* JADX INFO: renamed from: l */
    private static String f75823l;

    /* JADX INFO: renamed from: m */
    private static String f75824m;

    /* JADX INFO: renamed from: a */
    public static String m83613a(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            e.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0087 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0089 A[Catch: all -> 0x0053, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:12:0x0055, B:13:0x005c, B:17:0x0089), top: B:25:0x0003, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String m83611a() {
        String strM83612a;
        if (f75821j == null && f75822k == null) {
            try {
                Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                f75820i = declaredMethod;
                declaredMethod.setAccessible(true);
                f75821j = (String) f75820i.invoke(null, "ro.vivo.rom", "@><@");
                f75822k = (String) f75820i.invoke(null, "ro.vivo.rom.version", "@><@");
            } catch (Exception unused) {
                C24077o.m83639b("Device", "getRomCode error");
            }
            C24077o.m83645d("Device", "sRomProperty1 : " + f75821j + " ; sRomProperty2 : " + f75822k);
            strM83612a = m83612a(f75821j);
            if (TextUtils.isEmpty(strM83612a)) {
            }
        } else {
            C24077o.m83645d("Device", "sRomProperty1 : " + f75821j + " ; sRomProperty2 : " + f75822k);
            strM83612a = m83612a(f75821j);
            if (TextUtils.isEmpty(strM83612a)) {
                return strM83612a;
            }
            String strM83612a2 = m83612a(f75822k);
            if (TextUtils.isEmpty(strM83612a2)) {
                return null;
            }
            return strM83612a2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m83612a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("rom_([\\d]*).?([\\d]*)", 2).matcher(str);
        if (!matcher.find()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(matcher.group(1));
        sb.append(TextUtils.isEmpty(matcher.group(2)) ? "0" : matcher.group(2).substring(0, 1));
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m83615b(String str) {
        String strM83688b = C24088z.m83688b("ro.vivo.rom", "");
        String strM83688b2 = C24088z.m83688b("ro.vivo.rom.version", "");
        C24077o.m83645d("Device", "ro.vivo.rom = " + strM83688b + " ; ro.vivo.rom.version = " + strM83688b2);
        if (strM83688b == null || !strM83688b.contains(str)) {
            return strM83688b2 != null && strM83688b2.contains(str);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83614b() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            C24077o.m83645d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        C24077o.m83645d("Device", "Build.MANUFACTURER is " + str);
        return str.toLowerCase().contains("bbk") || str.toLowerCase().startsWith("vivo");
    }

    static {
        String strM83688b = C24088z.m83688b("ro.product.country.region", "N");
        f75813b = strM83688b;
        f75814c = "RU".equals(strM83688b);
        f75815d = ATCountryCode.INDIA.equals(strM83688b);
        f75816e = m83615b("rom_1.0");
        f75817f = m83615b("rom_2.0");
        f75818g = m83615b("rom_2.5");
        f75819h = m83615b("rom_3.0");
        f75821j = null;
        f75822k = null;
        f75823l = "";
        f75824m = "";
    }
}
