package com.smartdigimkt.p1408t0;

import android.text.TextUtils;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.smartdigimkt.t0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18941g extends AbstractC18944j {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f69985a = new AtomicReference(C18938d.f69963s);

    /* JADX INFO: renamed from: a */
    public static int m77872a(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77873a(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77874a(C17775s c17775s, String str) {
        return str != null && TextUtils.equals(str, AbstractC19100t.m78045b(c17775s.f65807y));
    }
}
