package com.amap.api.col.p094s;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.amap.api.col.s.cw */
/* JADX INFO: compiled from: RomIdentifier.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4193cw {

    /* JADX INFO: renamed from: a */
    public static volatile EnumC4192cv f8666a;

    /* JADX INFO: renamed from: b */
    public static Properties f8667b = m6284b();

    /* JADX INFO: renamed from: a */
    public static EnumC4192cv m6279a() {
        if (f8666a == null) {
            synchronized (C4193cw.class) {
                try {
                    if (f8666a == null) {
                        EnumC4192cv enumC4192cvM6280a = m6280a(Build.MANUFACTURER);
                        if ("".equals(enumC4192cvM6280a.m6274a())) {
                            Iterator it = Arrays.asList(EnumC4192cv.MIUI.m6274a(), EnumC4192cv.Flyme.m6274a(), EnumC4192cv.EMUI.m6274a(), EnumC4192cv.ColorOS.m6274a(), EnumC4192cv.FuntouchOS.m6274a(), EnumC4192cv.SmartisanOS.m6274a(), EnumC4192cv.AmigoOS.m6274a(), EnumC4192cv.Sense.m6274a(), EnumC4192cv.LG.m6274a(), EnumC4192cv.Google.m6274a(), EnumC4192cv.NubiaUI.m6274a()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    EnumC4192cv enumC4192cvM6280a2 = m6280a((String) it.next());
                                    if (!"".equals(enumC4192cvM6280a2.m6274a())) {
                                        enumC4192cvM6280a = enumC4192cvM6280a2;
                                        break;
                                    }
                                } else {
                                    enumC4192cvM6280a = EnumC4192cv.Other;
                                    break;
                                }
                            }
                        }
                        f8666a = enumC4192cvM6280a;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                }
            }
        }
        return f8666a;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC4192cv m6280a(String str) {
        if (str == null || str.length() <= 0) {
            return EnumC4192cv.Other;
        }
        EnumC4192cv enumC4192cv = EnumC4192cv.MIUI;
        if (str.equals(enumC4192cv.m6274a())) {
            if (m6282a(enumC4192cv)) {
                return enumC4192cv;
            }
        } else {
            EnumC4192cv enumC4192cv2 = EnumC4192cv.Flyme;
            if (str.equals(enumC4192cv2.m6274a())) {
                if (m6285b(enumC4192cv2)) {
                    return enumC4192cv2;
                }
            } else {
                EnumC4192cv enumC4192cv3 = EnumC4192cv.EMUI;
                if (str.equals(enumC4192cv3.m6274a())) {
                    if (m6287c(enumC4192cv3)) {
                        return enumC4192cv3;
                    }
                } else {
                    EnumC4192cv enumC4192cv4 = EnumC4192cv.ColorOS;
                    if (str.equals(enumC4192cv4.m6274a())) {
                        if (m6288d(enumC4192cv4)) {
                            return enumC4192cv4;
                        }
                    } else {
                        EnumC4192cv enumC4192cv5 = EnumC4192cv.FuntouchOS;
                        if (str.equals(enumC4192cv5.m6274a())) {
                            if (m6289e(enumC4192cv5)) {
                                return enumC4192cv5;
                            }
                        } else {
                            EnumC4192cv enumC4192cv6 = EnumC4192cv.SmartisanOS;
                            if (str.equals(enumC4192cv6.m6274a())) {
                                if (m6290f(enumC4192cv6)) {
                                    return enumC4192cv6;
                                }
                            } else {
                                EnumC4192cv enumC4192cv7 = EnumC4192cv.AmigoOS;
                                if (str.equals(enumC4192cv7.m6274a())) {
                                    if (m6291g(enumC4192cv7)) {
                                        return enumC4192cv7;
                                    }
                                } else {
                                    EnumC4192cv enumC4192cv8 = EnumC4192cv.EUI;
                                    if (str.equals(enumC4192cv8.m6274a())) {
                                        if (m6292h(enumC4192cv8)) {
                                            return enumC4192cv8;
                                        }
                                    } else {
                                        EnumC4192cv enumC4192cv9 = EnumC4192cv.Sense;
                                        if (str.equals(enumC4192cv9.m6274a())) {
                                            if (m6293i(enumC4192cv9)) {
                                                return enumC4192cv9;
                                            }
                                        } else {
                                            EnumC4192cv enumC4192cv10 = EnumC4192cv.LG;
                                            if (str.equals(enumC4192cv10.m6274a())) {
                                                if (m6294j(enumC4192cv10)) {
                                                    return enumC4192cv10;
                                                }
                                            } else {
                                                EnumC4192cv enumC4192cv11 = EnumC4192cv.Google;
                                                if (str.equals(enumC4192cv11.m6274a())) {
                                                    if (m6295k(enumC4192cv11)) {
                                                        return enumC4192cv11;
                                                    }
                                                } else {
                                                    EnumC4192cv enumC4192cv12 = EnumC4192cv.NubiaUI;
                                                    if (str.equals(enumC4192cv12.m6274a()) && m6296l(enumC4192cv12)) {
                                                        return enumC4192cv12;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return EnumC4192cv.Other;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6282a(EnumC4192cv enumC4192cv) {
        if (TextUtils.isEmpty(m6283b("ro.miui.ui.version.name"))) {
            return false;
        }
        String strM6283b = m6283b("ro.build.version.incremental");
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6285b(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.flyme.published");
        String strM6283b2 = m6283b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strM6283b) && TextUtils.isEmpty(strM6283b2)) {
            return false;
        }
        String strM6283b3 = m6283b("ro.build.display.id");
        m6281a(enumC4192cv, strM6283b3);
        enumC4192cv.m6278b(strM6283b3);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6287c(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b(C3657a.f4932a);
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6288d(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.build.version.opporom");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6289e(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6290f(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.smartisan.version");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6291g(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.build.display.id");
        if (TextUtils.isEmpty(strM6283b) || !strM6283b.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6292h(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.letv.release.version");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6293i(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.build.sense.version");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6294j(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m6295k(EnumC4192cv enumC4192cv) {
        if (!"android-google".equals(m6283b("ro.com.google.clientidbase"))) {
            return false;
        }
        String strM6283b = m6283b("ro.build.version.release");
        enumC4192cv.m6275a(Build.VERSION.SDK_INT);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m6296l(EnumC4192cv enumC4192cv) {
        String strM6283b = m6283b("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strM6283b)) {
            return false;
        }
        m6281a(enumC4192cv, strM6283b);
        enumC4192cv.m6278b(strM6283b);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m6281a(EnumC4192cv enumC4192cv, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                enumC4192cv.m6276a(strGroup);
                enumC4192cv.m6275a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6283b(String str) {
        String property = f8667b.getProperty("[" + str + "]", null);
        if (TextUtils.isEmpty(property)) {
            return m6286c(str);
        }
        return property.replace("[", "").replace("]", "");
    }

    /* JADX INFO: renamed from: c */
    public static String m6286c(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Properties m6284b() {
        Properties properties = new Properties();
        try {
            properties.load(Runtime.getRuntime().exec("getprop").getInputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return properties;
    }
}
