package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BeiZis {

    /* JADX INFO: renamed from: a */
    private static BeiZiCustomController f22686a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f22687b = false;

    /* JADX INFO: renamed from: c */
    private static String f22688c = "1.0.25";

    /* JADX INFO: renamed from: d */
    private static boolean f22689d = true;

    /* JADX INFO: renamed from: e */
    private static boolean f22690e = false;

    /* JADX INFO: renamed from: f */
    private static boolean f22691f = false;

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str) {
        f22689d = false;
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInitWithDomain(Context context, String str, String str2) {
        f22689d = false;
        if (TextUtils.isEmpty(str2)) {
            C6508q1.m23854i().m23862a(context, str, null, null);
        } else {
            C6508q1.m23854i().m23864b(str2).m23862a(context, str, null, null);
        }
    }

    public static void closeShakeAd() {
        f22691f = true;
    }

    public static String getBidToken(String str) {
        return C6508q1.m23854i().m23861a(str);
    }

    public static BeiZiCustomController getCustomController() {
        return f22686a;
    }

    public static String getOaidVersion() {
        return f22688c;
    }

    public static String getSdkVersion() {
        return "5.5.0.3";
    }

    public static boolean getTransferProtocol() {
        return f22690e;
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str) {
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void initWithDomain(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C6508q1.m23854i().m23862a(context, str, null, null);
        } else {
            C6508q1.m23854i().m23864b(str2).m23862a(context, str, null, null);
        }
    }

    public static boolean isCloseShakeAd() {
        return f22691f;
    }

    public static boolean isIsSyncInit() {
        return f22689d;
    }

    public static boolean isLimitPersonalAds() {
        return f22687b;
    }

    public static void setAnyCustomExt(Map<String, Object> map) {
        C6508q1.m23854i().m23863a(map);
    }

    public static void setLimitPersonalAds(boolean z) {
        f22687b = z;
    }

    public static void setOaidVersion(String str) {
        f22688c = str;
    }

    public static void setSupportPersonalized(boolean z) {
        AbstractC6149dl.m20766a(z);
    }

    public static void setTransferProtocol(boolean z) {
        f22690e = z;
    }

    public static void setUserAgent(String str) {
        C6633uf.m24733a().m24735a(str);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController) {
        f22686a = beiZiCustomController;
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiInitCallBack beiZiInitCallBack) {
        f22689d = false;
        C6508q1.m23854i().m23866b(beiZiInitCallBack);
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController, String str2) {
        f22686a = beiZiCustomController;
        C6508q1.m23854i().m23862a(context, str, str2, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInitWithDomain(Context context, String str, String str2, BeiZiInitCallBack beiZiInitCallBack) {
        f22689d = false;
        C6508q1.m23854i().m23866b(beiZiInitCallBack);
        if (!TextUtils.isEmpty(str2)) {
            C6508q1.m23854i().m23864b(str2).m23862a(context, str, null, null);
        } else {
            C6508q1.m23854i().m23862a(context, str, null, null);
        }
    }

    @RequiresPermission(C12995g.f54640a)
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3) {
        f22686a = beiZiCustomController;
        C6508q1.m23854i().m23862a(context, str, str2, str3);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, BeiZiInitCallBack beiZiInitCallBack) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23866b(beiZiInitCallBack);
        C6508q1.m23854i().m23862a(context, str, null, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23862a(context, str, str2, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, BeiZiInitCallBack beiZiInitCallBack) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23866b(beiZiInitCallBack);
        C6508q1.m23854i().m23862a(context, str, str2, null);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23862a(context, str, str2, str3);
    }

    @RequiresPermission(C12995g.f54640a)
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3, BeiZiInitCallBack beiZiInitCallBack) {
        f22686a = beiZiCustomController;
        f22689d = false;
        C6508q1.m23854i().m23866b(beiZiInitCallBack);
        C6508q1.m23854i().m23862a(context, str, str2, str3);
    }
}
