package com.byazt.p600qa;

import android.telephony.TelephonyManager;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.qa.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 80})
public class C9557w {
    /* JADX INFO: renamed from: vf */
    public static String m45831vf(TelephonyManager telephonyManager) throws SecurityException {
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("SensitiveUtils gDI c", null);
        }
        return telephonyManager.getDeviceId();
    }
}
