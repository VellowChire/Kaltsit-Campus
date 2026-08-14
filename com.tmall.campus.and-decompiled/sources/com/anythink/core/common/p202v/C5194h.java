package com.anythink.core.common.p202v;

import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p191u.C5160f;

/* JADX INFO: renamed from: com.anythink.core.common.v.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5194h {
    /* JADX INFO: renamed from: a */
    public static void m14464a(String str, String str2, ATAdInfo aTAdInfo, boolean z) {
        if (aTAdInfo != null) {
            return;
        }
        try {
            C5160f.m14180b("ATAdInfo is null", String.format("An exception occurred for placementId (%s) in the method %s. External adInfo is null: %s", str, str2, Boolean.valueOf(z)), C4569s.m8182b().m8338r());
        } catch (Throwable th) {
            Log.e(C5194h.class.getSimpleName(), "sendATAdInfoNullPointException error: " + th.getMessage());
        }
    }
}
