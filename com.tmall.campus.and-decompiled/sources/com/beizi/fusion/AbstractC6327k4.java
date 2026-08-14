package com.beizi.fusion;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.beizi.fusion.k4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6327k4 {
    /* JADX INFO: renamed from: a */
    public static File m22524a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getCacheDir();
        } catch (Exception unused) {
            return context.getCacheDir();
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m22525b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getFilesDir();
        } catch (Exception unused) {
            return context.getFilesDir();
        }
    }
}
