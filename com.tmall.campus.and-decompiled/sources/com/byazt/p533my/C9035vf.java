package com.byazt.p533my;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7734i;
import com.byazt.p432ie.C8273i;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p558o.C9268t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import com.huawei.hms.common.PackageConstants;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.byazt.my.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1396, 16})
public class C9035vf {
    /* JADX INFO: renamed from: vf */
    public static String m42443vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C9268t.m43784vf(new File(str));
    }

    /* JADX INFO: renamed from: vf */
    public static int m42442vf(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return 5;
        }
        return C9268t.m43778vf(str, new File(str2));
    }

    /* JADX INFO: renamed from: a */
    public static String m42439a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = C7321l.getContext().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return applicationInfo.sourceDir;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42444vf() {
        if (C7321l.m30801g().optInt("hook", 0) != 1) {
            return;
        }
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.my.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C7734i.m33799y();
                C9035vf.m42441t();
            }
        }, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m42441t() {
        try {
            Field declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return;
            }
            Class<?> cls = Class.forName("android.app.IActivityManager");
            declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, new vf(obj2)));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42445vf(Object[] objArr) {
        if (C7321l.m30801g().optInt("hook", 0) == 1 && (objArr[1] instanceof String)) {
            Object obj = objArr[2];
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                if ("android.intent.action.VIEW".equals(intent.getAction()) && C11042i.f50596vf.equals(intent.getType())) {
                    if (C7734i.m33782dt()) {
                        String strOptString = C7321l.m30801g().optString("hook_vivo_arg", "com.android.settings");
                        if ("null".equals(strOptString)) {
                            return;
                        }
                        objArr[1] = strOptString;
                        return;
                    }
                    if (C7734i.m33786i()) {
                        String strOptString2 = C7321l.m30801g().optString("hook_kllk_arg1", "com." + C11042i.f50595t + ".market");
                        if (!"null".equals(strOptString2)) {
                            objArr[1] = strOptString2;
                        }
                        String strOptString3 = C7321l.m30801g().optString("hook_kllk_arg2", BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO);
                        String strOptString4 = C7321l.m30801g().optString("hook_kllk_arg3", "m.store." + C11042i.f50595t + "mobile.com");
                        intent.putExtra(C11042i.f50595t + "_extra_pkg_name", strOptString3);
                        intent.putExtra("refererHost", strOptString4);
                        if (C7321l.m30801g().optInt("hook_kllk_arg4", 0) == 1) {
                            Intent intent2 = new Intent();
                            intent2.putExtra(C11042i.f50595t + "_extra_pkg_name", strOptString3);
                            intent2.putExtra("refererHost", strOptString4);
                            intent.putExtra("android.intent.extra.INTENT", intent2);
                            return;
                        }
                        return;
                    }
                    if (C7734i.m33796vf()) {
                        String strOptString5 = C7321l.m30801g().optString("hook_huawei_arg1", PackageConstants.SERVICES_PACKAGE_APPMARKET);
                        if (!"null".equals(strOptString5)) {
                            objArr[1] = strOptString5;
                        }
                        intent.putExtra("caller_package", C7321l.m30801g().optString("hook_huawei_arg2", PackageConstants.SERVICES_PACKAGE_APPMARKET));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.my.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1396, 303})
    public static class vf implements InvocationHandler {

        /* JADX INFO: renamed from: vf */
        public Object f40160vf;

        private vf(Object obj) {
            this.f40160vf = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if ("startActivity".contains(method.getName())) {
                    C9035vf.m42445vf(objArr);
                }
            } catch (Throwable unused) {
            }
            return method.invoke(this.f40160vf, objArr);
        }
    }
}
