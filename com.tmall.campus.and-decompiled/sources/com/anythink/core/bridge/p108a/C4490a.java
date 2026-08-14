package com.anythink.core.bridge.p108a;

import android.os.Bundle;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.bridge.p108a.C4491b.AnonymousClass4;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.p204b.C5185d;

/* JADX INFO: renamed from: com.anythink.core.bridge.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4490a {

    /* JADX INFO: renamed from: a */
    public static int f10548a = 5;

    /* JADX INFO: renamed from: b */
    public static int f10549b = 6;

    /* JADX INFO: renamed from: c */
    public static int f10550c = 7;

    /* JADX INFO: renamed from: e */
    private static volatile C4490a f10551e;

    /* JADX INFO: renamed from: d */
    private final String f10552d = C4490a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static C4490a m7531a() {
        if (f10551e == null) {
            synchronized (C4490a.class) {
                try {
                    if (f10551e == null) {
                        f10551e = new C4490a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10551e;
    }

    private C4490a() {
    }

    /* JADX INFO: renamed from: a */
    public static void m7532a(ATBaseAdAdapter aTBaseAdAdapter, int i, String str) {
        if (aTBaseAdAdapter != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("format", str);
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo != null) {
                    bundle.putInt("networkId", unitGroupInfo.m9795n());
                }
                C5185d.m14395a().m14405a((Runnable) C4491b.m7534a().new AnonymousClass4(i, C4569s.m8182b().m8317g(), bundle), 2);
            } catch (Throwable unused) {
            }
        }
    }
}
