package com.ubix.ssp.p1504ad.p1509e.p1531v.p1548b0;

import android.content.Context;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.b0.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23309a {
    /* JADX INFO: renamed from: a */
    public static String m79954a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getFilesDir() != null ? context.getFilesDir().getPath() : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
