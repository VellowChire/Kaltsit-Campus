package com.vivo.push;

import android.text.TextUtils;
import com.vivo.push.util.C24088z;

/* JADX INFO: renamed from: com.vivo.push.f */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC24046f implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f75746a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24045e f75747b;

    public RunnableC24046f(C24045e c24045e, String str) {
        this.f75747b = c24045e;
        this.f75746a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f75747b.f75729h == null || TextUtils.isEmpty(this.f75746a) || !C24088z.m83684a(this.f75747b.f75729h, this.f75747b.f75729h.getPackageName(), this.f75746a)) {
            return;
        }
        this.f75747b.m83536i();
    }
}
