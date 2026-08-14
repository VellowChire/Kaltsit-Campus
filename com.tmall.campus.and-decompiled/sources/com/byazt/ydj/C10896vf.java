package com.byazt.ydj;

import android.app.Activity;
import android.content.res.Resources;
import com.byazt.abs.C6958vf;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p792yo.InterfaceC10938vf;
import com.bytedance.pangle.activity.IPluginActivity;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.byazt.ydj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 16})
public class C10896vf {
    /* JADX INFO: renamed from: vf */
    public static void m53190vf(InterfaceC10938vf interfaceC10938vf, Activity activity) {
        try {
            FieldUtils.writeField(interfaceC10938vf, "mTheme", (Object) null);
            FieldUtils.writeField((Object) interfaceC10938vf, "mThemeResource", (Object) 0);
            int[] iArrM53192vf = m53192vf(activity);
            if (iArrM53192vf == null) {
                return;
            }
            for (int i : iArrM53192vf) {
                if (i != 0) {
                    interfaceC10938vf.setWrapperActivityTheme(i);
                }
            }
        } catch (Exception e) {
            C7565w.m32366vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int[] m53192vf(Activity activity) {
        Resources.Theme theme = activity.getTheme();
        if (theme == null) {
            return null;
        }
        try {
            if (C10890g.m53124fo()) {
                Object field = FieldUtils.readField(theme, "mThemeImpl");
                if (field == null) {
                    return null;
                }
                try {
                    Object objInvokeMethod = MethodUtils.invokeMethod(field, "getKey", new Object[0]);
                    if (objInvokeMethod != null) {
                        return (int[]) FieldUtils.readField(objInvokeMethod, "mResId");
                    }
                } catch (Exception unused) {
                }
                Object objInvoke = C6958vf.m26513vf(field.getClass(), "getKey", new Class[0]).invoke(field, new Object[0]);
                if (objInvoke == null) {
                    ZeusLogger.m55328d(ZeusLogger.TAG_ACTIVITY, "getKey failed!");
                    return null;
                }
                ZeusLogger.m55328d(ZeusLogger.TAG_ACTIVITY, "getKey success by doubleReflector!");
                return (int[]) C6958vf.m26512vf(objInvoke.getClass(), "mResId").get(objInvoke);
            }
            if (C10890g.m53120a()) {
                Object objInvokeMethod2 = MethodUtils.invokeMethod(theme, "getKey", new Object[0]);
                if (objInvokeMethod2 == null) {
                    return null;
                }
                return (int[]) FieldUtils.readField(objInvokeMethod2, "mResId");
            }
            String str = (String) MethodUtils.invokeMethod(theme, "getKey", new Object[0]);
            if (str == null) {
                return null;
            }
            String[] strArrSplit = str.trim().replace("!", "").split(TextNode.PADDING_TEXT);
            int[] iArr = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i], 16);
            }
            return iArr;
        } catch (Throwable th) {
            ZeusLogger.m55328d(ZeusLogger.TAG_ACTIVITY, "getKey exception!" + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53191vf(IPluginActivity iPluginActivity, Activity activity) {
        try {
            FieldUtils.writeField(iPluginActivity, "mTheme", (Object) null);
            FieldUtils.writeField((Object) iPluginActivity, "mThemeResource", (Object) 0);
            int[] iArrM53192vf = m53192vf(activity);
            if (iArrM53192vf == null) {
                return;
            }
            for (int i : iArrM53192vf) {
                if (i != 0) {
                    iPluginActivity.setProxyTheme2Plugin(i);
                }
            }
        } catch (Exception e) {
            C7565w.m32366vf(e);
        }
    }
}
