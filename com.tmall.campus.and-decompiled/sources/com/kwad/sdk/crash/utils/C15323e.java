package com.kwad.sdk.crash.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15323e {
    private static Context aWI;

    public static void init(Context context) {
        aWI = context;
    }

    @WorkerThread
    /* JADX INFO: renamed from: Nk */
    public static long m69824Nk() {
        long jM69826bZ = m69826bZ(aWI);
        m69825b(aWI, 1 + jM69826bZ);
        return jM69826bZ;
    }

    @WorkerThread
    /* JADX INFO: renamed from: b */
    private static boolean m69825b(Context context, long j) {
        if (context == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ksadsdk_crashseq", 0).edit();
        editorEdit.putLong("crashseq", j);
        return editorEdit.commit();
    }

    @WorkerThread
    /* JADX INFO: renamed from: bZ */
    private static long m69826bZ(Context context) {
        SharedPreferences sharedPreferences;
        if (context == null || (sharedPreferences = context.getSharedPreferences("ksadsdk_crashseq", 0)) == null) {
            return 0L;
        }
        return sharedPreferences.getLong("crashseq", 1L);
    }
}
