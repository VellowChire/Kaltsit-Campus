package com.beizi.fusion;

import android.app.ActivityManager;
import android.content.Context;
import com.beizi.fusion.InterfaceC6336kd;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.b0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6072b0 {

    /* JADX INFO: renamed from: a */
    private final String f23153a;

    /* JADX INFO: renamed from: b */
    private final String f23154b;

    /* JADX INFO: renamed from: c */
    private final String f23155c;

    /* JADX INFO: renamed from: d */
    private final C5987a0 f23156d;

    /* JADX INFO: renamed from: com.beizi.fusion.b0$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6072b0 f23157a = new C6072b0();
    }

    /* JADX INFO: renamed from: a */
    public static C6072b0 m20061a() {
        return b.f23157a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6281id m20063b() {
        return this.f23156d;
    }

    private C6072b0() {
        this.f23153a = "alE/Wd6TQF6QDt5MOuPgTJhj5qydYaJMv1s3ioRo108=";
        this.f23154b = "HmbXL1RJ0QhOMpVM8sDB4g==";
        this.f23155c = "Qw020bKiuI4Tpk03J/klVA==";
        if (b.f23157a != null) {
            throw new RuntimeException("Singleton ...");
        }
        this.f23156d = new C5987a0();
    }

    /* JADX INFO: renamed from: a */
    public boolean m20062a(Context context) {
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(context);
        if (c6211g == null) {
            return true;
        }
        return !AbstractC6561s.m24340a(c6211g.m21260a() != null ? r4.m24833p() : null, "allow_use_app_status", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m20064b(Context context) {
        boolean z;
        Object obj;
        Object obj2;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            InterfaceC6336kd interfaceC6336kd = (InterfaceC6336kd) C6229gh.m21489a().m25701b(context);
            interfaceC6336kd.mo21202a(EnumC6154e.ASNP_AES);
            InterfaceC6336kd.a aVar = InterfaceC6336kd.a.AS_LAST_OR_FIRST;
            Object objInvoke = ActivityManager.class.getMethod(interfaceC6336kd.mo21201a("alE/Wd6TQF6QDt5MOuPgTJhj5qydYaJMv1s3ioRo108=", "1001", aVar, true), null).invoke(activityManager, null);
            if (objInvoke instanceof List) {
                String str = context.getApplicationInfo().packageName;
                Iterator it = ((List) objInvoke).iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Class<?> cls = next.getClass();
                    try {
                        Field declaredField = cls.getDeclaredField(interfaceC6336kd.mo21201a("HmbXL1RJ0QhOMpVM8sDB4g==", "1001", aVar, true));
                        declaredField.setAccessible(true);
                        obj2 = declaredField.get(next);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    boolean zEquals = obj2 != null ? obj2.equals(str) : true;
                    try {
                        Field declaredField2 = cls.getDeclaredField(interfaceC6336kd.mo21201a("Qw020bKiuI4Tpk03J/klVA==", "1001", InterfaceC6336kd.a.AS_LAST_OR_FIRST, true));
                        declaredField2.setAccessible(true);
                        obj = declaredField2.get(next);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        z = iIntValue == 100 || iIntValue == 200;
                    }
                    return zEquals && z;
                }
            }
            return true;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return true;
        }
    }
}
