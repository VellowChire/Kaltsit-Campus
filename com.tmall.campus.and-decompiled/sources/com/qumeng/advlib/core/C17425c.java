package com.qumeng.advlib.core;

import android.content.Context;
import android.widget.LinearLayout;
import com.qumeng.advlib.common.C17415b;
import com.qumeng.advlib.common.C17417d;
import com.qumeng.advlib.p1285ui.banner.Banner;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.qumeng.advlib.core.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17425c {
    /* JADX INFO: renamed from: a */
    public static _factory m76387a(Context context, QMConfig qMConfig, String str) {
        return (_factory) C17415b.m76298c().m76300a(_factory.class, context, qMConfig, str);
    }

    /* JADX INFO: renamed from: b */
    public static IMultiAdRequest m76392b() {
        return (IMultiAdRequest) C17415b.m76298c().m76300a(IMultiAdRequest.class, new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public static Map<Class, String> m76394c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(_factory.class, "com.qumeng.advlib.__remote__.core.ICliFactory");
        linkedHashMap.put(Banner.class, "com.qumeng.advlib.__remote__.ui.banner._imp_adbanner");
        linkedHashMap.put(IADBrowser.class, "com.qumeng.advlib.__remote__.ui.front._imp_adbrowser");
        linkedHashMap.put(IInciteAd.class, "com.qumeng.advlib.__remote__.ui.front._imp_inciteadactivity");
        linkedHashMap.put(IMultiAdRequest.class, "com.qumeng.advlib.__remote__.core.MultiAdRequest");
        linkedHashMap.put(IMultiAdObject.class, "com.qumeng.advlib.__remote__.core.MultiAdObject");
        linkedHashMap.put(InterfaceC17424b.class, "com.qumeng.advlib.__remote__.__bootstrap__.LibInit");
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    public static IInciteAd m76395d() {
        return (IInciteAd) C17415b.m76298c().m76300a(IInciteAd.class, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public static String m76396e() {
        try {
            Field declaredField = C17415b.m76298c().m76302b(InterfaceC17424b.class).getDeclaredField("aisdk_lib_version");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            return obj instanceof String ? (String) obj : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static Banner m76388a(LinearLayout linearLayout) {
        return (Banner) C17415b.m76298c().m76300a(Banner.class, linearLayout);
    }

    /* JADX INFO: renamed from: b */
    public static void m76393b(boolean z) {
        try {
            C17417d.m76319b((Class<?>) C17415b.m76298c().m76302b(IMultiAdRequest.class)).m76331a("saveTwistSwitch", Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static IADBrowser m76386a() {
        return (IADBrowser) C17415b.m76298c().m76300a(IADBrowser.class, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m76391a(Class cls) {
        return C17415b.m76298c().m76302b(cls) == null;
    }

    /* JADX INFO: renamed from: a */
    public static void m76390a(boolean z) {
        try {
            C17417d.m76319b((Class<?>) C17415b.m76298c().m76302b(IMultiAdRequest.class)).m76331a("savePersonalRecommendSwitch", Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76389a(IMultiAdObject iMultiAdObject) {
        try {
            C17417d.m76309a(iMultiAdObject).m76335b("closeInteractionAd");
        } catch (Throwable unused) {
        }
    }
}
