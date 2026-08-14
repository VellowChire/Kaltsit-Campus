package com.kwad.components.core.p1037t;

import com.varbto.utils.api.UtilConst;
import java.util.Locale;

/* JADX INFO: renamed from: com.kwad.components.core.t.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13962e {
    /* JADX INFO: renamed from: a */
    public static String m64694a(long j, boolean z) {
        String[] strArr = {" B", " KB", " MB", " GB", " TB", " PB", " EB", " ZB", " YB"};
        if (j <= 1) {
            return j + UtilConst.CRASH_CAT_B;
        }
        double d = j;
        int iLog = (int) (Math.log(d) / Math.log(1024.0d));
        return String.format(Locale.ENGLISH, "%.1f%s", Double.valueOf(j > 1024 ? d / Math.pow(1024.0d, iLog) : d / 1024.0d), strArr[iLog]);
    }
}
