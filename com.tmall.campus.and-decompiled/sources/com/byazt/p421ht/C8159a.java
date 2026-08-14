package com.byazt.p421ht;

import android.content.Context;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.byazt.p350em.InterfaceC7651i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.ht.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 483, 63})
public class C8159a implements InterfaceC7651i {
    @Override // com.byazt.p350em.InterfaceC7651i
    /* JADX INFO: renamed from: vf */
    public boolean mo33163vf(Context context, TelephonyManager telephonyManager) {
        return m36940a(context, telephonyManager);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m36940a(Context context, TelephonyManager telephonyManager) {
        ServiceState serviceState;
        if (context != null && Build.VERSION.SDK_INT >= 29 && context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            try {
                int iM36941vf = m36941vf();
                if (iM36941vf == -1) {
                    serviceState = telephonyManager.getServiceState();
                } else {
                    Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getServiceStateForSubscriber", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    serviceState = (ServiceState) declaredMethod.invoke(telephonyManager, Integer.valueOf(iM36941vf));
                }
                return m36942vf(serviceState);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static int m36941vf() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36942vf(ServiceState serviceState) {
        try {
            Method method = serviceState.getClass().getMethod("getNrState", new Class[0]);
            if (method != null) {
                method.setAccessible(true);
                int iIntValue = ((Integer) method.invoke(serviceState, new Object[0])).intValue();
                return iIntValue == 3 || iIntValue == 2;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
