package com.network.diagnosis;

import android.content.Context;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkDiagnosis {
    public static boolean isNDValid = true;
    public static volatile Context sContext;
    public static volatile INetworkDiagnosisCenter sNetworkDiagnosisCenter;

    public static INetworkDiagnosisCenter get() {
        if (!isNDValid) {
            return null;
        }
        if (sNetworkDiagnosisCenter != null) {
            return sNetworkDiagnosisCenter;
        }
        synchronized (NetworkDiagnosis.class) {
            if (sNetworkDiagnosisCenter != null) {
                return sNetworkDiagnosisCenter;
            }
            try {
                Constructor<?> declaredConstructor = Class.forName("com.network.diagnosis.NetworkDiagnosisCenter").getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                sNetworkDiagnosisCenter = (INetworkDiagnosisCenter) declaredConstructor.newInstance(new Object[0]);
                sNetworkDiagnosisCenter.initialize(getContext());
            } catch (Throwable unused) {
                isNDValid = false;
            }
            return sNetworkDiagnosisCenter;
        }
    }

    public static void setContext(Context context) {
        if (context == null) {
            return;
        }
        sContext = context;
    }

    public static Context getContext() {
        if (sContext != null) {
            return sContext;
        }
        synchronized (NetworkDiagnosis.class) {
            if (sContext != null) {
                return sContext;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                sContext = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return sContext;
        }
    }
}
