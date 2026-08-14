package com.huawei.secure.android.common.util;

import android.app.Activity;
import android.view.Window;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public class ScreenUtil {
    private static final String TAG = "ScreenUtil";

    /* JADX INFO: renamed from: t */
    private static final int f53942t = 524288;

    public static void enableScreenshots(Activity activity) {
        m57595b(activity, 8192);
    }

    public static void disableScreenshots(Activity activity) {
        m57594a(activity, 8192);
    }

    /* JADX INFO: renamed from: a */
    private static void m57594a(Activity activity, int i) {
        if (activity == null || activity.isFinishing()) {
            LogsUtil.m57574e("", "activity is null");
        } else {
            activity.getWindow().addFlags(i);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m57595b(Activity activity, int i) {
        if (activity == null || activity.isFinishing()) {
            LogsUtil.m57574e("", "activity is null");
        } else {
            activity.getWindow().clearFlags(i);
        }
    }

    public static void hideOverlayWindows(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            Window window = activity.getWindow();
            Method declaredMethod = Class.forName("android.view.Window").getDeclaredMethod("addPrivateFlags", Integer.TYPE);
            AccessController.doPrivileged(new C12782a(declaredMethod));
            declaredMethod.invoke(window, 524288);
        } catch (ClassNotFoundException unused) {
            LogsUtil.m57574e(TAG, "hideOverlayWindows ClassNotFoundException");
        } catch (IllegalAccessException unused2) {
            LogsUtil.m57574e(TAG, "hideOverlayWindows IllegalAccessException");
        } catch (NoSuchMethodException unused3) {
            LogsUtil.m57574e(TAG, "hideOverlayWindows NoSuchMethodException");
        } catch (InvocationTargetException unused4) {
            LogsUtil.m57574e(TAG, "hideOverlayWindows InvocationTargetException");
        }
    }

    /* JADX INFO: renamed from: com.huawei.secure.android.common.util.ScreenUtil$a */
    public static class C12782a implements PrivilegedAction {

        /* JADX INFO: renamed from: u */
        Method f53943u;

        public C12782a(Method method) {
            this.f53943u = method;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Method method = this.f53943u;
            if (method == null) {
                return null;
            }
            method.setAccessible(true);
            return null;
        }
    }
}
