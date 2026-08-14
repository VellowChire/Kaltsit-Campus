package com.alipay.mobile.bqcscanservice.behavior;

import android.os.AsyncTask;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public class WalletBury {
    public static final String TAG = "WalletBury";

    public static void addWalletBury(final String str, final Class[] clsArr, final Object[] objArr) {
        new AsyncTask<Object, Object, Object>() { // from class: com.alipay.mobile.bqcscanservice.behavior.WalletBury.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object... objArr2) {
                try {
                    Class.forName("com.alipay.mobile.bqcscanservice.behavior.BehaviorBury").getMethod(str, clsArr).invoke(null, objArr);
                } catch (ClassNotFoundException e) {
                    MPaasLogger.m2338e(WalletBury.TAG, e.getMessage());
                } catch (IllegalAccessException e2) {
                    MPaasLogger.m2338e(WalletBury.TAG, e2.getMessage());
                } catch (NoSuchMethodException e3) {
                    MPaasLogger.m2338e(WalletBury.TAG, e3.getMessage());
                } catch (InvocationTargetException e4) {
                    MPaasLogger.m2338e(WalletBury.TAG, e4.getMessage());
                }
                return null;
            }
        }.execute(new Object[0]);
    }
}
