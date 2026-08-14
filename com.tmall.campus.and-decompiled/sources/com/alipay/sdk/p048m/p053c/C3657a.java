package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;
import com.alipay.sdk.p048m.p055d.C3670a;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3657a {

    /* JADX INFO: renamed from: a */
    public static final String f4932a = "ro.build.version.emui";

    /* JADX INFO: renamed from: b */
    public static final String f4933b = "hw_sc.build.platform.version";

    /* JADX INFO: renamed from: a */
    public static InterfaceC3649b m2473a(Context context) {
        String str = Build.BRAND;
        C3670a.m2491b("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || str.equalsIgnoreCase("honor") || str.equalsIgnoreCase("华为")) {
            return new C3658b();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C3665i();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C3664h();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C3662f();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C3659c();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C3661e();
        }
        if (str.equalsIgnoreCase("samsung")) {
            return new C3663g();
        }
        if (m2475a()) {
            return new C3658b();
        }
        if (str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU) || str.equalsIgnoreCase("mblu")) {
            return new C3660d();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2475a() {
        return (TextUtils.isEmpty(m2474a(f4932a)) && TextUtils.isEmpty(m2474a(f4933b))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static String m2474a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
