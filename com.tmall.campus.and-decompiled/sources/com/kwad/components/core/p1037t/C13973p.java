package com.kwad.components.core.p1037t;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.kwad.sdk.utils.C15547ab;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.kwad.components.core.t.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13973p {
    private static int SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
    private static Method alP;
    private static Method alQ;
    private static Field alR;

    static {
        try {
            alP = Activity.class.getMethod("setStatusBarDarkIcon", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        try {
            alQ = Activity.class.getMethod("setStatusBarDarkIcon", Boolean.TYPE);
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
        try {
            alR = WindowManager.LayoutParams.class.getField("statusBarColor");
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
        try {
            SYSTEM_UI_FLAG_LIGHT_STATUS_BAR = ((Integer) C15547ab.m70803c(View.class, "SYSTEM_UI_FLAG_LIGHT_STATUS_BAR")).intValue();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64732b(Activity activity, boolean z) {
        m64729a(activity, true, true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64731a(WindowManager.LayoutParams layoutParams, String str, boolean z) {
        try {
            int iIntValue = ((Integer) C15547ab.getField(layoutParams, str)).intValue();
            int iIntValue2 = ((Integer) C15547ab.getField(layoutParams, "meizuFlags")).intValue();
            int i = z ? iIntValue | iIntValue2 : (~iIntValue) & iIntValue2;
            if (iIntValue2 == i) {
                return false;
            }
            C15547ab.m70798a(layoutParams, "meizuFlags", Integer.valueOf(i));
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m64733g(View view, boolean z) {
        int i;
        int systemUiVisibility = view.getSystemUiVisibility();
        if (z) {
            i = SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | systemUiVisibility;
        } else {
            i = (~SYSTEM_UI_FLAG_LIGHT_STATUS_BAR) & systemUiVisibility;
        }
        if (i != systemUiVisibility) {
            view.setSystemUiVisibility(i);
        }
    }

    private static void setStatusBarColor(Window window, int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        Field field = alR;
        if (field != null) {
            try {
                if (field.getInt(attributes) != 0) {
                    alR.set(attributes, 0);
                    window.setAttributes(attributes);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64730a(Window window, boolean z) {
        View decorView = window.getDecorView();
        if (decorView != null) {
            m64733g(decorView, z);
            setStatusBarColor(window, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m64729a(Activity activity, boolean z, boolean z2) {
        Method method = alQ;
        if (method != null) {
            try {
                method.invoke(activity, Boolean.valueOf(z));
                return;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return;
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
                return;
            }
        }
        m64730a(activity.getWindow(), z);
    }
}
