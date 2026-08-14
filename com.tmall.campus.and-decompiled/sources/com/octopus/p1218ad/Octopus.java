package com.octopus.p1218ad;

import android.content.Context;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.utilities.IS2SManager;
import com.octopus.p1218ad.model.UserProfile;
import com.octopus.p1218ad.p1232d.p1256b.C17178g;

/* JADX INFO: loaded from: classes6.dex */
public class Octopus {

    /* JADX INFO: renamed from: a */
    private static OctopusAdSdkController f62283a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f62284b = false;

    /* JADX INFO: renamed from: c */
    private static UserProfile f62285c;

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str) {
        C17306q.m75560a().m75579a(context, str);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str, OctopusAdSdkController octopusAdSdkController) {
        if (f62283a == null) {
            f62283a = octopusAdSdkController;
        }
        C17306q.m75560a().m75579a(context, str);
        C17306q.m75560a().m75586b(str);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str, OctopusAdSdkController octopusAdSdkController, String str2) {
        if (f62283a == null) {
            f62283a = octopusAdSdkController;
        }
        C17306q.m75560a().m75579a(context, str);
        if ("OctopusGroup".equals(str2)) {
            C17306q.m75560a().m75580a(str);
        } else {
            C17306q.m75560a().m75586b(str);
        }
    }

    public static IS2SManager getS2SManger() {
        return C17306q.m75560a();
    }

    public static OctopusAdSdkController getCustomController() {
        return f62283a;
    }

    public static void setCustomController(OctopusAdSdkController octopusAdSdkController) {
        f62283a = octopusAdSdkController;
    }

    public static void setUserProfile(UserProfile userProfile) {
        f62285c = userProfile;
    }

    public static UserProfile getUserProfile() {
        return f62285c;
    }

    public static void setAppMuted(boolean z) {
        C17306q.m75560a().m75583a(z);
    }

    public static void setAppVolume(float f) {
        C17306q.m75560a().m75577a(f);
    }

    public static void logTagInfo(String str, boolean z) {
        C17306q.m75560a().m75582a(str, z);
    }

    public static void useHttps(boolean z) {
        C17306q.m75560a().f64252g = z;
    }

    public static boolean isHttpsEnabled() {
        return C17306q.m75560a().f64252g;
    }

    public static boolean isLimitPersonalAds() {
        return f62284b;
    }

    public static void setLimitPersonalAds(boolean z) {
        f62284b = z;
    }

    public static void setIsDownloadDirect(boolean z) {
        C17306q.m75560a().m75587b(z);
    }

    public static void setTimeout(int i) {
        C17306q.m75560a().m75585b(i);
    }

    public static String getSdkVersion() {
        return "2.6.5.7";
    }

    public static String getOaid(Context context) {
        return C17178g.m74456a(context);
    }
}
