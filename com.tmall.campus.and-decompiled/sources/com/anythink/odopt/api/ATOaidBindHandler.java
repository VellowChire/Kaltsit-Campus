package com.anythink.odopt.api;

import android.content.Context;
import com.anythink.odopt.p222a.InterfaceC5547a;
import com.anythink.odopt.p222a.p223a.p224a.C5549a;

/* JADX INFO: loaded from: classes2.dex */
public class ATOaidBindHandler {
    private static boolean allowUserBindOaidService = true;

    public static void handleInitOaidBind(Context context, InterfaceC5547a interfaceC5547a) {
        try {
            if (allowUserBindOaidService) {
                new C5549a().m17051a(context, interfaceC5547a);
            } else if (interfaceC5547a != null) {
                interfaceC5547a.mo17048a("No Support Oaid");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setAllowUseBindOaidService(boolean z) {
        allowUserBindOaidService = z;
    }
}
