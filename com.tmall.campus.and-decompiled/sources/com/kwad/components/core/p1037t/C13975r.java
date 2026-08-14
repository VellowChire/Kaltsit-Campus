package com.kwad.components.core.p1037t;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.t.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13975r {
    /* JADX INFO: renamed from: a */
    public static float m64735a(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            C14994c.printStackTraceOnly(e);
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m64736m(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            C14994c.printStackTraceOnly(e);
            return 0;
        }
    }
}
