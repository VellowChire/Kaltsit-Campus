package com.smartdigimkt.p1345j;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.j.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18088b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f67105a = 0;

    /* JADX INFO: renamed from: a */
    public static String m77172a(Context context, String str) {
        if (C19229g.m78213f().m78221a("it_src")) {
            return "";
        }
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return context.getPackageManager().getInstallerPackageName(str);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m77173b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 256) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m77174c(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77171a(Context context, EnumC17875c enumC17875c) {
        if (context == null || enumC17875c == null) {
            return "";
        }
        switch (enumC17875c.ordinal()) {
            case 1:
                return context.getResources().getString(AbstractC19247k.m78322a(context, "cta_downloading", "string"));
            case 2:
            case 3:
            case 5:
                return context.getResources().getString(AbstractC19247k.m78322a(context, "cta_download_paused", "string"));
            case 4:
                return context.getResources().getString(AbstractC19247k.m78322a(context, "cta_download_finished", "string"));
            case 6:
                return context.getResources().getString(AbstractC19247k.m78322a(context, "cta_download_installed", "string"));
            default:
                return "";
        }
    }
}
