package com.kwad.sdk.utils;

import com.kwad.sdk.core.p1107d.C14994c;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bw */
/* JADX INFO: loaded from: classes5.dex */
public final class C15597bw {
    /* JADX INFO: renamed from: aw */
    public static String m71271aw(long j) {
        if (j <= 0 || j >= 86400000) {
            return "00:00";
        }
        try {
            long j2 = j / 1000;
            long j3 = j2 % 60;
            long j4 = (j2 / 60) % 60;
            long j5 = j2 / 3600;
            Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
            if (j5 > 0) {
                return formatter.format("%d:%02d:%02d", Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString();
            }
            return formatter.format("%02d:%02d", Long.valueOf(j4), Long.valueOf(j3)).toString();
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return "";
        }
    }
}
