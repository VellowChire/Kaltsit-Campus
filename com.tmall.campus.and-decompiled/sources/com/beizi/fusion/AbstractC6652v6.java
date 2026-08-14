package com.beizi.fusion;

import android.app.Application;

/* JADX INFO: renamed from: com.beizi.fusion.v6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6652v6 {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f26767a = false;

    /* JADX INFO: renamed from: a */
    public static void m24955a(Application application) {
        if (f26767a) {
            return;
        }
        synchronized (AbstractC6652v6.class) {
            try {
                if (!f26767a) {
                    C6596t6.m24577a(application);
                    f26767a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
