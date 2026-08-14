package com.byazt.aze;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.byazt.ohi.C9293a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.aze.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 431, 15})
public class C7141t {

    /* JADX INFO: renamed from: vf */
    public static boolean f29802vf = false;

    /* JADX INFO: renamed from: vf */
    public static boolean m29202vf(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m29201vf();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return m29198a();
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m29201vf() {
        return m29197a(C3657a.f4932a);
    }

    /* JADX INFO: renamed from: a */
    private static String m29197a(String str) {
        BufferedReader bufferedReader;
        String line = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            line = bufferedReader.readLine();
            bufferedReader.close();
            C7143w.m29216vf(bufferedReader);
            return line;
        } catch (Throwable unused2) {
            C7143w.m29216vf(bufferedReader);
            return line;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m29198a() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase(Locale.getDefault()).startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m29200t() {
        if (!f29802vf) {
            try {
                Class.forName("miui.os.Build");
                C9293a.f41218vf = true;
                f29802vf = true;
                return true;
            } catch (Exception unused) {
                f29802vf = true;
            }
        }
        return C9293a.f41218vf;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m29199dt() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }
}
