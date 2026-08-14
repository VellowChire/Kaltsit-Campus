package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.gr */
/* JADX INFO: compiled from: RomIdentifier.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3983gr {

    /* JADX INFO: renamed from: a */
    public static volatile EnumC3982gq f7093a;

    /* JADX INFO: renamed from: b */
    public static Properties f7094b = m4752b();

    /* JADX INFO: renamed from: a */
    public static EnumC3982gq m4747a() {
        if (f7093a == null) {
            synchronized (C3983gr.class) {
                try {
                    if (f7093a == null) {
                        EnumC3982gq enumC3982gqM4748a = m4748a(Build.MANUFACTURER);
                        if ("".equals(enumC3982gqM4748a.m4742a())) {
                            Iterator it = Arrays.asList(EnumC3982gq.MIUI.m4742a(), EnumC3982gq.Flyme.m4742a(), EnumC3982gq.EMUI.m4742a(), EnumC3982gq.ColorOS.m4742a(), EnumC3982gq.FuntouchOS.m4742a(), EnumC3982gq.SmartisanOS.m4742a(), EnumC3982gq.AmigoOS.m4742a(), EnumC3982gq.Sense.m4742a(), EnumC3982gq.LG.m4742a(), EnumC3982gq.Google.m4742a(), EnumC3982gq.NubiaUI.m4742a()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    EnumC3982gq enumC3982gqM4748a2 = m4748a((String) it.next());
                                    if (!"".equals(enumC3982gqM4748a2.m4742a())) {
                                        enumC3982gqM4748a = enumC3982gqM4748a2;
                                        break;
                                    }
                                } else {
                                    enumC3982gqM4748a = EnumC3982gq.Other;
                                    break;
                                }
                            }
                        }
                        f7093a = enumC3982gqM4748a;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                }
            }
        }
        return f7093a;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC3982gq m4748a(String str) {
        if (str == null || str.length() <= 0) {
            return EnumC3982gq.Other;
        }
        EnumC3982gq enumC3982gq = EnumC3982gq.MIUI;
        if (str.equals(enumC3982gq.m4742a())) {
            if (m4750a(enumC3982gq)) {
                return enumC3982gq;
            }
        } else {
            EnumC3982gq enumC3982gq2 = EnumC3982gq.Flyme;
            if (str.equals(enumC3982gq2.m4742a())) {
                if (m4753b(enumC3982gq2)) {
                    return enumC3982gq2;
                }
            } else {
                EnumC3982gq enumC3982gq3 = EnumC3982gq.EMUI;
                if (str.equals(enumC3982gq3.m4742a())) {
                    if (m4755c(enumC3982gq3)) {
                        return enumC3982gq3;
                    }
                } else {
                    EnumC3982gq enumC3982gq4 = EnumC3982gq.ColorOS;
                    if (str.equals(enumC3982gq4.m4742a())) {
                        if (m4756d(enumC3982gq4)) {
                            return enumC3982gq4;
                        }
                    } else {
                        EnumC3982gq enumC3982gq5 = EnumC3982gq.FuntouchOS;
                        if (str.equals(enumC3982gq5.m4742a())) {
                            if (m4757e(enumC3982gq5)) {
                                return enumC3982gq5;
                            }
                        } else {
                            EnumC3982gq enumC3982gq6 = EnumC3982gq.SmartisanOS;
                            if (str.equals(enumC3982gq6.m4742a())) {
                                if (m4758f(enumC3982gq6)) {
                                    return enumC3982gq6;
                                }
                            } else {
                                EnumC3982gq enumC3982gq7 = EnumC3982gq.AmigoOS;
                                if (str.equals(enumC3982gq7.m4742a())) {
                                    if (m4759g(enumC3982gq7)) {
                                        return enumC3982gq7;
                                    }
                                } else {
                                    EnumC3982gq enumC3982gq8 = EnumC3982gq.EUI;
                                    if (str.equals(enumC3982gq8.m4742a())) {
                                        if (m4760h(enumC3982gq8)) {
                                            return enumC3982gq8;
                                        }
                                    } else {
                                        EnumC3982gq enumC3982gq9 = EnumC3982gq.Sense;
                                        if (str.equals(enumC3982gq9.m4742a())) {
                                            if (m4761i(enumC3982gq9)) {
                                                return enumC3982gq9;
                                            }
                                        } else {
                                            EnumC3982gq enumC3982gq10 = EnumC3982gq.LG;
                                            if (str.equals(enumC3982gq10.m4742a())) {
                                                if (m4762j(enumC3982gq10)) {
                                                    return enumC3982gq10;
                                                }
                                            } else {
                                                EnumC3982gq enumC3982gq11 = EnumC3982gq.Google;
                                                if (str.equals(enumC3982gq11.m4742a())) {
                                                    if (m4763k(enumC3982gq11)) {
                                                        return enumC3982gq11;
                                                    }
                                                } else {
                                                    EnumC3982gq enumC3982gq12 = EnumC3982gq.NubiaUI;
                                                    if (str.equals(enumC3982gq12.m4742a()) && m4764l(enumC3982gq12)) {
                                                        return enumC3982gq12;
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
        return EnumC3982gq.Other;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4750a(EnumC3982gq enumC3982gq) {
        if (TextUtils.isEmpty(m4751b("ro.miui.ui.version.name"))) {
            return false;
        }
        String strM4751b = m4751b("ro.build.version.incremental");
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4753b(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.flyme.published");
        String strM4751b2 = m4751b("ro.meizu.setupwizard.flyme");
        if (TextUtils.isEmpty(strM4751b) && TextUtils.isEmpty(strM4751b2)) {
            return false;
        }
        String strM4751b3 = m4751b("ro.build.display.id");
        m4749a(enumC3982gq, strM4751b3);
        enumC3982gq.m4746b(strM4751b3);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4755c(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b(C3657a.f4932a);
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4756d(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.build.version.opporom");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4757e(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4758f(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.smartisan.version");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4759g(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.build.display.id");
        if (TextUtils.isEmpty(strM4751b) || !strM4751b.matches("amigo([\\d.]+)[a-zA-Z]*")) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m4760h(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.letv.release.version");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m4761i(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.build.sense.version");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m4762j(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("sys.lge.lgmdm_version");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m4763k(EnumC3982gq enumC3982gq) {
        if (!"android-google".equals(m4751b("ro.com.google.clientidbase"))) {
            return false;
        }
        String strM4751b = m4751b("ro.build.version.release");
        enumC3982gq.m4743a(Build.VERSION.SDK_INT);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m4764l(EnumC3982gq enumC3982gq) {
        String strM4751b = m4751b("ro.build.nubia.rom.code");
        if (TextUtils.isEmpty(strM4751b)) {
            return false;
        }
        m4749a(enumC3982gq, strM4751b);
        enumC3982gq.m4746b(strM4751b);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m4749a(EnumC3982gq enumC3982gq, String str) {
        Matcher matcher = Pattern.compile("([\\d.]+)[^\\d]*").matcher(str);
        if (matcher.find()) {
            try {
                String strGroup = matcher.group(1);
                enumC3982gq.m4744a(strGroup);
                enumC3982gq.m4743a(Integer.parseInt(strGroup.split("\\.")[0]));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4751b(String str) {
        String property = f7094b.getProperty("[" + str + "]", null);
        if (TextUtils.isEmpty(property)) {
            return m4754c(str);
        }
        return property.replace("[", "").replace("]", "");
    }

    /* JADX INFO: renamed from: c */
    public static String m4754c(String str) throws Throwable {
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
    public static Properties m4752b() {
        Properties properties = new Properties();
        try {
            properties.load(Runtime.getRuntime().exec("getprop").getInputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return properties;
    }
}
