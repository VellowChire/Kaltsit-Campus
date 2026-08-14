package p007cj.mobile.p013jt.common.utils;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Pair;
import java.util.List;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2314g {

    /* JADX INFO: renamed from: a */
    public static String f3262a = "";

    /* JADX INFO: renamed from: b */
    public static List f3263b;

    /* JADX INFO: renamed from: c */
    public static List f3264c;

    /* JADX INFO: renamed from: d */
    public static List f3265d;

    /* JADX INFO: renamed from: e */
    public static String f3266e;

    /* JADX INFO: renamed from: f */
    public static Pair f3267f;

    /* JADX INFO: renamed from: a */
    public static void m1490a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(new C2311f(), intentFilter);
    }
}
