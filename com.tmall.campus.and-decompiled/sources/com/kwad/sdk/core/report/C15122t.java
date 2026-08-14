package com.kwad.sdk.core.report;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.UUID;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C15122t {
    private static String aWG = m68744Nm();
    private static long aWH = 0;
    private static Context aWI;

    public static void init(Context context) {
        aWI = context;
    }

    /* JADX INFO: renamed from: Ni */
    public static String m68740Ni() {
        C14994c.m68247d("ReportIdManager", ">> updateSessionId");
        String strM68744Nm = m68744Nm();
        aWG = strM68744Nm;
        return strM68744Nm;
    }

    /* JADX INFO: renamed from: Nj */
    public static String m68741Nj() {
        return aWG;
    }

    @WorkerThread
    /* JADX INFO: renamed from: Nk */
    public static long m68742Nk() {
        long jM68746bZ = m68746bZ(aWI);
        m68745b(aWI, 1 + jM68746bZ);
        return jM68746bZ;
    }

    /* JADX INFO: renamed from: Nl */
    public static long m68743Nl() {
        return aWH;
    }

    /* JADX INFO: renamed from: Nm */
    private static String m68744Nm() {
        return UUID.randomUUID().toString();
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    private static boolean m68745b(Context context, long j) {
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ksadsdk_seq", 0).edit();
        editorEdit.putLong("seq", j);
        return editorEdit.commit();
    }

    @WorkerThread
    /* JADX INFO: renamed from: bZ */
    private static long m68746bZ(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_seq", 0)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("seq", 1L);
    }
}
