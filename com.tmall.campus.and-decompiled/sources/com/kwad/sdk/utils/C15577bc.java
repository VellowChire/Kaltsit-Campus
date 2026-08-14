package com.kwad.sdk.utils;

import android.content.Context;
import android.content.res.Resources;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bc */
/* JADX INFO: loaded from: classes5.dex */
public final class C15577bc {
    private static String getPackageName(Context context) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu()) {
            return "com.kwad.sdk";
        }
        return context.getPackageName();
    }

    private static int getIdentifier(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, getPackageName(context));
    }

    public static int getId(Context context, String str) {
        return getIdentifier(context, str, "id");
    }

    public static int getAppIconId(Context context) {
        int i;
        try {
            i = C15546aa.getPackageInfo(context.getApplicationContext(), context.getPackageName(), 64).applicationInfo.icon;
        } catch (Throwable unused) {
            i = 0;
        }
        return i <= 0 ? m71072aD(context, "ksad_notification_small_icon") : i;
    }

    /* JADX INFO: renamed from: aD */
    public static int m71072aD(Context context, String str) {
        Resources resourcesM71073dN = m71073dN(context);
        if (resourcesM71073dN == null) {
            resourcesM71073dN = context.getResources();
        }
        return resourcesM71073dN.getIdentifier(str, "drawable", context.getPackageName());
    }

    /* JADX INFO: renamed from: dN */
    public static Resources m71073dN(Context context) {
        if (context == null) {
            return null;
        }
        return ServiceProvider.m70651Ud().getResources();
    }
}
