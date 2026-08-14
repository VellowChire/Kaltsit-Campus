package com.smartdigimkt.odopt.api;

import android.content.Context;
import com.smartdigimkt.p1363m.InterfaceC18194a;
import com.smartdigimkt.p1375o.C18362b;

/* JADX INFO: loaded from: classes6.dex */
public class ATOaidBindHandler {
    private static boolean allowUserBindOaidService = true;

    public static void handleInitOaidBind(Context context, InterfaceC18194a interfaceC18194a) {
        try {
            if (allowUserBindOaidService) {
                new C18362b().m77365a(context, interfaceC18194a);
            } else if (interfaceC18194a != null) {
                interfaceC18194a.mo77269a("No Support Oaid");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setAllowUseBindOaidService(boolean z) {
        allowUserBindOaidService = z;
    }
}
