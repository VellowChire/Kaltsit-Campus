package com.kwad.sdk.crash.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15327i {
    private static SimpleDateFormat bgs = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: aT */
    public static String m69888aT(long j) {
        if (j <= 0) {
            return "unknown";
        }
        return bgs.format(new Date(j));
    }
}
