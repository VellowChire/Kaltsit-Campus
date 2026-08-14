package com.beizi.fusion;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: renamed from: com.beizi.fusion.cl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6121cl {
    /* JADX INFO: renamed from: a */
    private static boolean m20476a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20477b(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }
}
