package com.alipay.mobile.bqcscanservice.perf;

import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public class WalletPerformanceBooster {
    public static final String TAG = "WalletPerformanceBooster";

    public static void execute(String str, Class[] clsArr, Object[] objArr) {
        try {
            Class.forName("com.alipay.mobile.bqcscanservice.perf.mtk.MtkPpsBooster").getMethod(str, clsArr).invoke(null, objArr);
        } catch (ClassNotFoundException e) {
            MPaasLogger.m2338e(TAG, e.getMessage());
        } catch (IllegalAccessException e2) {
            MPaasLogger.m2338e(TAG, e2.getMessage());
        } catch (NoSuchMethodException e3) {
            MPaasLogger.m2338e(TAG, e3.getMessage());
        } catch (InvocationTargetException e4) {
            MPaasLogger.m2338e(TAG, e4.getMessage());
        }
    }
}
