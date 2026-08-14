package com.smartdigimkt.p1339i;

import android.app.NotificationManager;

/* JADX INFO: renamed from: com.smartdigimkt.i.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18029h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18030i f66643a;

    public RunnableC18029h(C18030i c18030i) {
        this.f66643a = c18030i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            NotificationManager notificationManager = this.f66643a.f66645a;
            if (notificationManager != null) {
                notificationManager.cancelAll();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
