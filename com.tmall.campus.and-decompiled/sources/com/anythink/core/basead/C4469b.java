package com.anythink.core.basead;

import android.content.Context;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5173ad;

/* JADX INFO: renamed from: com.anythink.core.basead.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4469b {

    /* JADX INFO: renamed from: a */
    private static volatile C4469b f10430a;

    private C4469b() {
    }

    /* JADX INFO: renamed from: a */
    public static C4469b m7444a() {
        if (f10430a == null) {
            synchronized (C4469b.class) {
                try {
                    if (f10430a == null) {
                        f10430a = new C4469b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10430a;
    }

    /* JADX INFO: renamed from: a */
    private static void m7448a(Context context, String str, String str2) {
        C5173ad.m14315b(context, C4570t.b.f11860f, str, str2);
    }

    /* JADX INFO: renamed from: b */
    private static String m7449b(Context context, String str) {
        return C5173ad.m14317c(context, C4570t.b.f11860f, str, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m7447a(Context context, String str) {
        C5173ad.m14306a(context, C4570t.b.f11860f, str);
    }

    /* JADX INFO: renamed from: a */
    private static String m7445a(C4682x c4682x) {
        if (c4682x == null) {
            return "";
        }
        return m7446a(c4682x.f13642a, c4682x.f13646e, c4682x.f13651j);
    }

    /* JADX INFO: renamed from: a */
    public static String m7446a(String str, String str2, int i) {
        return str + "_" + str2 + "_" + i;
    }
}
