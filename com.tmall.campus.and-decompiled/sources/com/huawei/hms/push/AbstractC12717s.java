package com.huawei.hms.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.push.s */
/* JADX INFO: compiled from: CommFun.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12717s {

    /* JADX INFO: renamed from: a */
    public static final Object f53596a = new Object();

    /* JADX INFO: renamed from: b */
    public static int f53597b = -1;

    /* JADX INFO: renamed from: a */
    public static boolean m57279a(Context context) {
        HMSLog.m57334d("CommFun", "existFrameworkPush:" + f53597b);
        try {
            File file = new File("/system/framework/hwpush.jar");
            if (m57278a()) {
                HMSLog.m57334d("CommFun", "push jarFile is exist");
                return true;
            }
            if (!file.isFile()) {
                return false;
            }
            HMSLog.m57334d("CommFun", "push jarFile is exist");
            return true;
        } catch (Exception e) {
            HMSLog.m57337e("CommFun", "get Apk version faild ,Exception e= " + e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m57281b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.huawei.android.pushagent", 0).versionCode;
        } catch (Exception unused) {
            HMSLog.m57337e("CommFun", "get nc versionCode error");
            return -1L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m57284c() {
        return HwBuildEx.VERSION.EMUI_SDK_INT < 19;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m57285d(Context context) {
        HMSLog.m57334d("CommFun", "existFrameworkPush:" + f53597b);
        synchronized (f53596a) {
            try {
                int i = f53597b;
                if (-1 != i) {
                    return 1 == i;
                }
                if (m57279a(context)) {
                    f53597b = 1;
                } else {
                    f53597b = 0;
                }
                return 1 == f53597b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m57283c(Context context) {
        return AGConnectServicesConfig.fromContext(context).getString("client/project_id");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57282b() {
        return HwBuildEx.VERSION.EMUI_SDK_INT >= 21;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57278a() {
        try {
            Class<?> cls = Class.forName("huawei.cust.HwCfgFilePolicy");
            Integer num = (Integer) cls.getDeclaredField("CUST_TYPE_CONFIG").get(cls);
            num.intValue();
            File file = (File) cls.getDeclaredMethod("getCfgFile", String.class, Integer.TYPE).invoke(cls, "jars/hwpush.jar", num);
            if (file != null && file.exists()) {
                StringBuilder sb = new StringBuilder();
                sb.append("get push cust File path is ");
                sb.append(file.getCanonicalPath());
                HMSLog.m57334d("CommFun", sb.toString());
                return true;
            }
        } catch (IOException unused) {
            HMSLog.m57337e("CommFun", "check jarFile exist but get not path");
        } catch (ClassNotFoundException unused2) {
            HMSLog.m57337e("CommFun", "HwCfgFilePolicy ClassNotFoundException");
        } catch (IllegalAccessException unused3) {
            HMSLog.m57337e("CommFun", "check cust exist push IllegalAccessException.");
        } catch (IllegalArgumentException unused4) {
            HMSLog.m57337e("CommFun", "check cust exist push IllegalArgumentException.");
        } catch (NoSuchFieldException unused5) {
            HMSLog.m57337e("CommFun", "check cust exist push NoSuchFieldException.");
        } catch (NoSuchMethodException unused6) {
            HMSLog.m57337e("CommFun", "check cust exist push NoSuchMethodException.");
        } catch (SecurityException unused7) {
            HMSLog.m57337e("CommFun", "check cust exist push SecurityException.");
        } catch (InvocationTargetException unused8) {
            HMSLog.m57337e("CommFun", "check cust exist push InvocationTargetException.");
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57280a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject == null || (TextUtils.isEmpty(str) && jSONObject2 == null);
    }
}
