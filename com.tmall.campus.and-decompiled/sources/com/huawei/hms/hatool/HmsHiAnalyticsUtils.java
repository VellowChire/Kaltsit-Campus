package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class HmsHiAnalyticsUtils {
    public static void enableLog() {
        C12646l1.m56927a();
    }

    public static boolean getInitFlag() {
        return AbstractC12640j1.m56855b();
    }

    public static void init(Context context, boolean z, boolean z2, boolean z3, String str, String str2) {
        new C12643k1(context).m56893a(z).m56896c(z2).m56895b(z3).m56891a(0, str).m56891a(1, str).m56892a(str2).m56894a();
    }

    public static void onEvent(Context context, String str, String str2) {
        AbstractC12640j1.m56854a(context, str, str2);
    }

    public static void onReport() {
        AbstractC12640j1.m56856c();
    }

    public static void onEvent(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        AbstractC12640j1.m56853a(i, str, linkedHashMap);
    }
}
